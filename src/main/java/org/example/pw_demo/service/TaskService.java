package org.example.pw_demo.service;

import org.example.pw_demo.model.Task;
import org.example.pw_demo.model.enums.Priority;
import org.example.pw_demo.model.enums.TaskStatus;
import org.example.pw_demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    public List<Task> findByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public Task save(Task task) {
        return taskRepository.save(task);
    }

    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    public long count() {
        return taskRepository.count();
    }

    public long countOverdue() {
        return taskRepository.countByDueDateBeforeAndStatusNot(LocalDate.now(), TaskStatus.DONE);
    }

    public List<Task> filter(TaskStatus status, Priority priority, String search) {
        if (search != null && !search.isBlank()) {
            return taskRepository.findByTitleContainingIgnoreCase(search.trim());
        }
        if (status != null && priority != null) {
            return taskRepository.findByStatusAndPriority(status, priority);
        }
        if (status != null) {
            return taskRepository.findByStatus(status);
        }
        if (priority != null) {
            return taskRepository.findByPriority(priority);
        }
        return taskRepository.findAll();
    }
}
