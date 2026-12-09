package com.todo.rails.elite.starter.code.controller;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
@AutoConfigureMockMvc(addFilters = false) // disable security filters for this unit test
class TaskControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private TaskService taskService;

	private Task sampleTask;

	@BeforeEach
	void setUp() {
		sampleTask = new Task("Sample Task", "This is a sample task.", false, LocalDate.now());
	}

	@Test
	void getAllTasks_Success() throws Exception {
		when(taskService.getAllTasks()).thenReturn(List.of(sampleTask));
		mockMvc.perform(get("/api/tasks/all")
						.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].title").value("Sample Task"));
	}
}
