package com.todo.rails.elite.starter.code.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.repository.TaskRepository;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// TODO 8: reformat code. Use your IDE's formatting tools to ensure consistent indentation and spacing.
// TODO 9: add method comments. Add method-level comments to explain the purpose and logic of methods.
// TODO 16: Log Exceptions. Use SLF4J to log exceptions in the service and controller layers. (DONE)

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    // TODO 16: Add SLF4J logger here (done)
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(@NotNull(message = "Task cannot be null") Task task) throws RuntimeException {
        if (taskRepository.findByTitle(task.getTitle()).isPresent()) {
            logger.warn("Attempted to add task with duplicate title '{}'", task.getTitle());
            throw new RuntimeException("Task already exists");
        }
        try {
            Task savedTask = taskRepository.save(task);
            logger.info("Added task '{}' with id {}", savedTask.getTitle(), savedTask.getId());
            return savedTask;
        } catch (RuntimeException e) {
            logger.error("Failed to save task '{}': {}", task.getTitle(), e.getMessage(), e);
            throw e;
        }
    }

    public Task getTaskById(@NotNull(message = "Id cannot be null") Long id) throws RuntimeException {
        try {
            return taskRepository.findById(id)
                    .orElseThrow(
                            () -> new RuntimeException("Task not found")
                    );
        } catch (RuntimeException e) {
            logger.warn("Task with id {} not found: {}", id, e.getMessage());
            throw e;
        }
    }

    public Task getTaskByTitle(
            @NotNull(message = "Title cannot be null")
            @NotBlank(message = "Title cannot be blank")
            String title
    ) throws RuntimeException {
        try {
            return taskRepository.findByTitle(title)
                    .orElseThrow(
                            () -> new RuntimeException("Task not found")
                    );
        } catch (RuntimeException e) {
            logger.warn("Task with title '{}' not found: {}", title, e.getMessage());
            throw e;
        }
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        logger.info("Fetched {} task(s)", tasks.size());
        return tasks;
    }

    public Task updateTask(@NotNull(message = "Task cannot be null") Task task) throws RuntimeException {
        // TODO 10: use meaningful names. Rename variables and methods for clarity. Ex - taskByTitle can be refactored to existingTask.
        Optional<Task> taskByTitle = taskRepository.findByTitle(task.getTitle());
        if (taskByTitle.isEmpty()) {
            logger.warn("Attempted to update non-existent task '{}'", task.getTitle());
            throw new RuntimeException("Task not found");
        }
        try {
            Task taskToUpdate = taskByTitle.get();
            taskToUpdate.setTitle(task.getTitle());
            taskToUpdate.setDescription(task.getDescription());
            taskToUpdate.setCompleted(task.isCompleted());
            taskToUpdate.setDueDate(task.getDueDate());
            Task updatedTask = taskRepository.save(taskToUpdate);
            logger.info("Updated task '{}'", updatedTask.getTitle());
            return updatedTask;
        } catch (RuntimeException e) {
            logger.error("Failed to update task '{}': {}", task.getTitle(), e.getMessage(), e);
            throw e;
        }
    }

    public void deleteTask(@NotNull(message = "Task cannot be null") Task task) throws RuntimeException {
        Optional<Task> taskByTitle = taskRepository.findByTitle(task.getTitle());
        if (taskByTitle.isEmpty()) {
            logger.warn("Attempted to delete non-existent task '{}'", task.getTitle());
            throw new RuntimeException("Task not found");
        }
        try {
            taskRepository.delete(task);
            logger.info("Deleted task '{}'", task.getTitle());
        } catch (RuntimeException e) {
            logger.error("Failed to delete task '{}': {}", task.getTitle(), e.getMessage(), e);
            throw e;
        }
    }

    public List<Task> getPendingTasks() {
        List<Task> allTasks = getAllTasks();
        if (allTasks.isEmpty()) {
            return List.of();
        }
        return allTasks.stream()
                .filter(task -> !task.isCompleted())
                .toList();
    }

    public List<Task> getCompletedTasks() {
        List<Task> allTasks = getAllTasks();
        if (allTasks.isEmpty()) {
            return List.of();
        }
        return allTasks.stream()
                .filter(Task::isCompleted)
                .toList();
    }

    public List<Task> getTodayTasks() {
        List<Task> allTasks = getAllTasks();
        if (allTasks.isEmpty()) {
            return List.of();
        }
        return allTasks.stream()
                .filter(
                        task -> !task.isCompleted()
                )
                .filter(
                        task -> task.getDueDate()
                                .isEqual(LocalDate.now())
                )
                .toList();
    }
}
