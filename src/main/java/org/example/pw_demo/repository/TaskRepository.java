package org.example.pw_demo.repository;

import org.example.pw_demo.model.Task;
import org.example.pw_demo.model.enums.Priority;
import org.example.pw_demo.model.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProjectId(Long projectId);
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByPriority(Priority priority);
    List<Task> findByTitleContainingIgnoreCase(String title);
    List<Task> findByStatusAndPriority(TaskStatus status, Priority priority);
    long countByDueDateBeforeAndStatusNot(LocalDate date, TaskStatus status);
}
