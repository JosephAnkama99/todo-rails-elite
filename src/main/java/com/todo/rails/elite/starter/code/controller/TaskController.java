package com.todo.rails.elite.starter.code.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

	private final TaskService taskService;

	@Autowired
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@GetMapping("/all")
	public ResponseEntity<List<Task>> getAllTasks() {
		logger.info("GET /api/tasks/all - fetching all tasks");
		try {
			return ResponseEntity.ok(taskService.getAllTasks());
		} catch (Exception exception) {
			logger.error("GET /api/tasks/all failed: {}", exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<Task> getTaskById(@PathVariable(name = "id") Long id) {
		logger.info("GET /api/tasks/{} - fetching task by id", id);
		try {
			return ResponseEntity.ok(taskService.getTaskById(id));
		} catch (Exception exception) {
			logger.error("GET /api/tasks/{} failed: {}", id, exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/title/{title}")
	public ResponseEntity<Task> getTaskByTitle(@PathVariable(name = "title") String title) {
		logger.info("GET /api/tasks/title/{} - fetching task by title", title);
		try {
			return ResponseEntity.ok(taskService.getTaskByTitle(title));
		} catch (Exception exception) {
			logger.error("GET /api/tasks/title/{} failed: {}", title, exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ModelAndView addTask(@ModelAttribute Task task) {
		logger.info("POST /api/tasks/add - adding task '{}'", task.getTitle());
		try {
			Task addedTask = taskService.addTask(task);
			return new ModelAndView("redirect:/tasks");
		} catch (Exception exception) {
			logger.error("POST /api/tasks/add failed for task '{}': {}", task.getTitle(), exception.getMessage(), exception);
			return new ModelAndView("redirect:/tasks/add", "task", task);
		}
	}

	@RequestMapping(value = "/update/{id}", method = RequestMethod.GET)
	public ModelAndView updateTask(@PathVariable(name = "id") Long id) {
		logger.info("GET /api/tasks/update/{} - loading task for edit", id);
		Task taskById = taskService.getTaskById(id);
		if (taskById != null) {
			taskById.setDueDate(
					LocalDate.parse(
							DateTimeFormatter.ofPattern("yyyy-MM-dd")
									.format(
											taskById.getDueDate()
									)
					)
			);
			return new ModelAndView("edit", "task", taskById);
		} else {
			logger.warn("Task with id {} not found for edit", id);
			throw new RuntimeException("Task not found");
		}
	}

	@PostMapping("/update")
	public ModelAndView updateTask(@ModelAttribute Task task) {
		logger.info("POST /api/tasks/update - updating task '{}'", task.getTitle());
		try {
			Task updatedTask = taskService.updateTask(task);
			return new ModelAndView("redirect:/tasks", "task", updatedTask);
		} catch (Exception exception) {
			logger.error("POST /api/tasks/update failed for task '{}': {}", task.getTitle(), exception.getMessage(), exception);
			throw new RuntimeException("Task not found");
		}
	}

	@PostMapping("/complete/{id}")
	public ModelAndView completeTask(@PathVariable Long id) {
		logger.info("POST /api/tasks/complete/{} - completing task", id);
		try {
			Task taskById = taskService.getTaskById(id);
			taskById.setCompleted(true);
			taskService.updateTask(taskById);
			return new ModelAndView("redirect:/");
		} catch (Exception exception) {
			logger.error("POST /api/tasks/complete/{} failed: {}", id, exception.getMessage(), exception);
			return new ModelAndView("redirect:/");
		}
	}

	@RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
	public ModelAndView deleteTask(@PathVariable Long id) {
		logger.info("DELETE /api/tasks/delete/{} - deleting task", id);
		try {
			Task taskById = taskService.getTaskById(id);
			taskService.deleteTask(taskById);
			return new ModelAndView("redirect:/");
		} catch (Exception exception) {
			logger.error("DELETE /api/tasks/delete/{} failed: {}", id, exception.getMessage(), exception);
			return new ModelAndView("redirect:/");
		}
	}

	@GetMapping("/pending")
	public ResponseEntity<List<Task>> getPendingTasks() {
		logger.info("GET /api/tasks/pending - fetching pending tasks");
		try {
			return ResponseEntity.ok(taskService.getPendingTasks());
		} catch (Exception exception) {
			logger.error("GET /api/tasks/pending failed: {}", exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/completed")
	public ResponseEntity<List<Task>> getCompletedTasks() {
		logger.info("GET /api/tasks/completed - fetching completed tasks");
		try {
			return ResponseEntity.ok(taskService.getCompletedTasks());
		} catch (Exception exception) {
			logger.error("GET /api/tasks/completed failed: {}", exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/today")
	public ResponseEntity<List<Task>> getTodayTasks() {
		logger.info("GET /api/tasks/today - fetching tasks due today");
		try {
			return ResponseEntity.ok(taskService.getTodayTasks());
		} catch (Exception exception) {
			logger.error("GET /api/tasks/today failed: {}", exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}
}
