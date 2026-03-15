package org.example.pw_demo.controller;

import jakarta.validation.Valid;
import org.example.pw_demo.model.Project;
import org.example.pw_demo.model.enums.ProjectStatus;
import org.example.pw_demo.service.ProjectService;
import org.example.pw_demo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final TaskService taskService;

    public ProjectController(ProjectService projectService, TaskService taskService) {
        this.projectService = projectService;
        this.taskService = taskService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("projects", projectService.findAll());
        return "projects/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("statuses", ProjectStatus.values());
        return "projects/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Project project,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", ProjectStatus.values());
            return "projects/form";
        }
        projectService.save(project);
        redirectAttributes.addFlashAttribute("success", "Project saved successfully!");
        return "redirect:/projects";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        return projectService.findById(id).map(project -> {
            model.addAttribute("project", project);
            model.addAttribute("tasks", taskService.findByProjectId(id));
            return "projects/detail";
        }).orElse("redirect:/projects");
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        return projectService.findById(id).map(project -> {
            model.addAttribute("project", project);
            model.addAttribute("statuses", ProjectStatus.values());
            return "projects/form";
        }).orElse("redirect:/projects");
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        projectService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Project deleted successfully!");
        return "redirect:/projects";
    }
}
