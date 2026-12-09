package com.todo.rails.elite.starter.code.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tasks")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Task title is required")
	@Size(max = 100, message = "Task title must not exceed 100 characters")
	@Column(name = "title", unique = true, nullable = false)
	private String title;

	@NotBlank(message = "Task description is required")
	@Size(max = 500, message = "Task description must not exceed 500 characters")
	@Column(name = "description", nullable = false)
	private String description;

	@Column(name = "completed", nullable = false)
	private boolean completed;

	@NotNull(message = "Task due date is required")
	@Column(name = "due_date", nullable = false)
	private LocalDate dueDate;

	public Task() {
	}

	public Task(String title, String description, boolean completed, LocalDate dueDate) {
		this.title = title;
		this.description = description;
		this.completed = completed;
		this.dueDate = dueDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	@Override
	public String toString() {
		return "Task{" +
				"id=" + id +
				", title='" + title + '\'' +
				", description='" + description + '\'' +
				", completed=" + completed +
				", dueDate=" + dueDate +
				'}';
	}
}
