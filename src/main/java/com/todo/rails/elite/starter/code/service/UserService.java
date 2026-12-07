package com.todo.rails.elite.starter.code.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.todo.rails.elite.starter.code.model.User;
import com.todo.rails.elite.starter.code.repository.UserRepository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Service
public class UserService {
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);

	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;

	@Autowired
	public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	// add a user
	public User addUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isPresent()) {
			logger.warn("Attempted to register duplicate username '{}'", user.getUsername());
			throw new RuntimeException("Username already exists");
		}
		if (userRepository.findByEmail(user.getEmail()).isPresent()) {
			logger.warn("Attempted to register duplicate email '{}'", user.getEmail());
			throw new RuntimeException("Email already exists");
		}
		String password = user.getPassword();
		// TODO 7: enable password encoder in user service
		// learner should encode the password and set it on user
		// user.setPassword(passwordEncoder.encode(...));
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRoles("ROLE_USER");
		try {
			User savedUser = userRepository.save(user);
			logger.info("Registered new user '{}'", savedUser.getUsername());
			return savedUser;
		} catch (RuntimeException e) {
			logger.error("Failed to save user '{}': {}", user.getUsername(), e.getMessage(), e);
			throw e;
		}
	}

	// get a user by username
	public User getUserByUsername(
			@NotNull(message = "Username cannot be null")
			@NotBlank(message = "Username cannot be blank")
			String username
	) {
		try {
			return userRepository.findByUsername(username)
					.orElseThrow(
							() -> new RuntimeException("User not found")
					);
		} catch (RuntimeException e) {
			logger.warn("User with username '{}' not found: {}", username, e.getMessage());
			throw e;
		}
	}

	// get a user by email
	public User getUserByEmail(
			@NotNull(message = "Email cannot be null")
			@NotBlank(message = "Email cannot be blank")
			@Email(message = "Email should be valid")
			String email
	) {
		try {
			return userRepository.findByEmail(email)
					.orElseThrow(
							() -> new RuntimeException("User not found")
					);
		} catch (RuntimeException e) {
			logger.warn("User with email '{}' not found: {}", email, e.getMessage());
			throw e;
		}
	}

	// get a user by id
	public User getUserById(
			@NotNull(message = "Id cannot be null")
			Long id
	) {
		try {
			return userRepository.findById(id)
					.orElseThrow(
							() -> new RuntimeException("User not found")
					);
		} catch (RuntimeException e) {
			logger.warn("User with id {} not found: {}", id, e.getMessage());
			throw e;
		}
	}

	// update a user
	public User updateUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isEmpty()) {
			logger.warn("Attempted to update non-existent user '{}'", user.getUsername());
			throw new RuntimeException("User not found");
		}
		try {
			User updatedUser = userRepository.save(user);
			logger.info("Updated user '{}'", updatedUser.getUsername());
			return updatedUser;
		} catch (RuntimeException e) {
			logger.error("Failed to update user '{}': {}", user.getUsername(), e.getMessage(), e);
			throw e;
		}
	}

	// delete a user
	public void deleteUser(@NotNull(message = "User cannot be null") User user) {
		if (userRepository.findByUsername(user.getUsername()).isEmpty()) {
			logger.warn("Attempted to delete non-existent user '{}'", user.getUsername());
			throw new RuntimeException("User not found");
		}
		try {
			userRepository.delete(user);
			logger.info("Deleted user '{}'", user.getUsername());
		} catch (RuntimeException e) {
			logger.error("Failed to delete user '{}': {}", user.getUsername(), e.getMessage(), e);
			throw e;
		}
	}

	public List<User> getAllUsers() {
		if (userRepository.findAll().isEmpty()) {
			logger.warn("No users found when fetching all users");
			throw new RuntimeException("No users found");
		}
		return userRepository.findAll();
	}
}
