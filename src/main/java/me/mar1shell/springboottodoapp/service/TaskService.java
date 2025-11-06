package me.mar1shell.springboottodoapp.service;

import me.mar1shell.springboottodoapp.dto.request.TaskRequest;
import me.mar1shell.springboottodoapp.dto.response.TaskResponse;
import me.mar1shell.springboottodoapp.model.Task;
import me.mar1shell.springboottodoapp.model.User;

import java.util.List;

public interface TaskService {
    TaskResponse mapToResponse(Task task);
    List<TaskResponse> getAllTasksForUser(User user);
    TaskResponse createTask(TaskRequest taskRequest, User user);
    TaskResponse updateTask(Long taskId, TaskRequest taskRequest, User user);
    void deleteTask(Long taskId, User user);
}
