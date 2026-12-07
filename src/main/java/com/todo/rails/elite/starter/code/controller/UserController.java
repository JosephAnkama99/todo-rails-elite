package com.todo.rails.elite.starter.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todo.rails.elite.starter.code.model.User;
import com.todo.rails.elite.starter.code.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private static final Logger logger = LoggerFactory.getLogger(UserController.class);

	private final UserService userService;

	@Autowired
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/all")
	public ResponseEntity<Iterable<User>> getAllUsers() {
		logger.info("GET /api/users/all - fetching all users");
		try {
			Iterable<User> allUsers = userService.getAllUsers();
			return ResponseEntity.ok(allUsers);
		} catch (Exception exception) {
			logger.error("GET /api/users/all failed: {}", exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable(name = "id") Long id) {
		logger.info("GET /api/users/{} - fetching user by id", id);
		try {
			User userById = userService.getUserById(id);
			return ResponseEntity.ok(userById);
		} catch (Exception exception) {
			logger.error("GET /api/users/{} failed: {}", id, exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/username/{username}")
	public ResponseEntity<User> getUseByUsername(@PathVariable(name = "username") String username) {
		logger.info("GET /api/users/username/{} - fetching user by username", username);
		try {
			User userByUsername = userService.getUserByUsername(username);
			return ResponseEntity.ok(userByUsername);
		} catch (Exception exception) {
			logger.error("GET /api/users/username/{} failed: {}", username, exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}


	@GetMapping("/email/{email}")
	public ResponseEntity<User> getUserByEmail(@PathVariable(name = "email") String email) {
		logger.info("GET /api/users/email/{} - fetching user by email", email);
		try {
			User userByEmail = userService.getUserByEmail(email);
			return ResponseEntity.ok(userByEmail);
		} catch (Exception exception) {
			logger.error("GET /api/users/email/{} failed: {}", email, exception.getMessage(), exception);
			return ResponseEntity.notFound().build();
		}
	}

	@PutMapping("/update")
	public ResponseEntity<String> updateUser(@RequestBody User user) {
		logger.info("PUT /api/users/update - updating user '{}'", user.getUsername());
		try {
			User updatedUser = userService.updateUser(user);
			return ResponseEntity.ok("User: " + updatedUser.getUsername() + " updated successfully");
		} catch (Exception exception) {
			logger.error("PUT /api/users/update failed for user '{}': {}", user.getUsername(), exception.getMessage(), exception);
			return ResponseEntity.badRequest().body(exception.getLocalizedMessage());
		}
	}

	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteUser(@RequestBody User user) {
		logger.info("DELETE /api/users/delete - deleting user '{}'", user.getUsername());
		try {
			userService.deleteUser(user);
			return ResponseEntity.ok("User: " + user.getUsername() + " deleted successfully");
		} catch (Exception exception) {
			logger.error("DELETE /api/users/delete failed for user '{}': {}", user.getUsername(), exception.getMessage(), exception);
			return ResponseEntity.badRequest().body(exception.getLocalizedMessage());
		}
	}
}
