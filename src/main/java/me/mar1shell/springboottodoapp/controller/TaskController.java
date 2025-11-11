package me.mar1shell.springboottodoapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.TaskRequest;
import me.mar1shell.springboottodoapp.dto.response.TaskResponse;
import me.mar1shell.springboottodoapp.model.User;
import me.mar1shell.springboottodoapp.service.AuthenticationService;
import me.mar1shell.springboottodoapp.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    private final AuthenticationService authenticationService;

    private User getAuthenticatedUser(UserDetails userDetails) {
        return authenticationService.getUserFromDetails(userDetails);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest, @AuthenticationPrincipal UserDetails userDetails) {
        User user = getAuthenticatedUser(userDetails);

        TaskResponse taskResponse = taskService.createTask(taskRequest, user);

        return new ResponseEntity<>(taskResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getAuthenticatedUser(userDetails);

        List<TaskResponse> taskResponse = taskService.getAllTasksForUser(user);

        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id,
                                                   @Valid @RequestBody TaskRequest taskRequest,
                                                   @AuthenticationPrincipal UserDetails userDetails) throws NoResourceFoundException {
        User user = getAuthenticatedUser(userDetails);

        TaskResponse taskResponse = taskService.updateTask(id, taskRequest, user);

        return new ResponseEntity<>(taskResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) throws NoResourceFoundException {
        User user = getAuthenticatedUser(userDetails);

        taskService.deleteTask(id, user);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}