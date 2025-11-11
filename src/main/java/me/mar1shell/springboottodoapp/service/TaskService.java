package me.mar1shell.springboottodoapp.service;

import me.mar1shell.springboottodoapp.dto.request.TaskRequest;
import me.mar1shell.springboottodoapp.dto.response.TaskResponse;
import me.mar1shell.springboottodoapp.model.Task;
import me.mar1shell.springboottodoapp.model.User;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

public interface TaskService {
    TaskResponse mapToTaskResponse(Task task);
    List<TaskResponse> getAllTasksForUser(User user);
    TaskResponse createTask(TaskRequest taskRequest, User user);
    TaskResponse updateTask(Long taskId, TaskRequest taskRequest, User user) throws NoResourceFoundException;
    void deleteTask(Long taskId, User user) throws NoResourceFoundException;
}
