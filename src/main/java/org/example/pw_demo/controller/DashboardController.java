package org.example.pw_demo.controller;

import jakarta.servlet.http.HttpSession;
import org.example.pw_demo.model.User;
import org.example.pw_demo.service.ProjectService;
import org.example.pw_demo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ProjectService projectService;
    private final TaskService taskService;

    public DashboardController(ProjectService projectService, TaskService taskService) {
        this.projectService = projectService;
        this.taskService = taskService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        model.addAttribute("user", user);
        model.addAttribute("totalProjects", projectService.count());
        model.addAttribute("totalTasks", taskService.count());
        model.addAttribute("overdueTasks", taskService.countOverdue());
        return "dashboard";
    }
}
