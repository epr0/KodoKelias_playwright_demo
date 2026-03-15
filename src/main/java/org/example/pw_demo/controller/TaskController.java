package org.example.pw_demo.controller;

import jakarta.validation.Valid;
import org.example.pw_demo.model.Task;
import org.example.pw_demo.model.enums.Priority;
import org.example.pw_demo.model.enums.TaskStatus;
import org.example.pw_demo.service.ProjectService;
import org.example.pw_demo.service.TaskService;
import org.example.pw_demo.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final ProjectService projectService;
    private final UserService userService;

    public TaskController(TaskService taskService, ProjectService projectService, UserService userService) {
        this.taskService = taskService;
        this.projectService = projectService;
        this.userService = userService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) TaskStatus status,
                       @RequestParam(required = false) Priority priority,
                       @RequestParam(required = false) String search,
                       Model model) {
        model.addAttribute("tasks", taskService.filter(status, priority, search));
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedPriority", priority);
        model.addAttribute("search", search);
        return "tasks/list";
    }

    @GetMapping("/new")
    public String newForm(@RequestParam(required = false) Long projectId, Model model) {
        Task task = new Task();
        if (projectId != null) {
            projectService.findById(projectId).ifPresent(task::setProject);
        }
        model.addAttribute("task", task);
        addFormAttributes(model);
        return "tasks/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Task task,
                       BindingResult result,
                       @RequestParam(name = "project.id") Long projectId,
                       @RequestParam(name = "assignedTo.id", required = false) Long assignedToId,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            addFormAttributes(model);
            return "tasks/form";
        }
        projectService.findById(projectId).ifPresent(task::setProject);
        if (assignedToId != null) {
            userService.findById(assignedToId).ifPresent(task::setAssignedTo);
        } else {
            task.setAssignedTo(null);
        }
        taskService.save(task);
        redirectAttributes.addFlashAttribute("success", "Task saved successfully!");
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        return taskService.findById(id).map(task -> {
            model.addAttribute("task", task);
            addFormAttributes(model);
            return "tasks/form";
        }).orElse("redirect:/tasks");
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskService.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Task deleted successfully!");
        return "redirect:/tasks";
    }

    private void addFormAttributes(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", Priority.values());
    }
}
