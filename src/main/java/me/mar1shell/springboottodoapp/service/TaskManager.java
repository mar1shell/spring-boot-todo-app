package me.mar1shell.springboottodoapp.service;

import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.TaskRequest;
import me.mar1shell.springboottodoapp.dto.response.TaskResponse;
import me.mar1shell.springboottodoapp.exception.ResourceNotFoundException;
import me.mar1shell.springboottodoapp.model.Task;
import me.mar1shell.springboottodoapp.model.User;
import me.mar1shell.springboottodoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskManager implements TaskService {
    private final TaskRepository taskRepository;

    @Override
    public TaskResponse createTask(TaskRequest taskRequest, User user) {
        Task task = Task.builder()
                .title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .user(user)
                .build();

        task = taskRepository.save(task);

        return mapToResponse(task);
    }

    @Override
    public void deleteTask(Long taskId, User user) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("task not found"));

        taskRepository.delete(task);
    }

    @Override
    public List<TaskResponse> getAllTasksForUser(User user) {
        return taskRepository.findByUser(user).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.isCompleted())
                .userId(task.getUser().getId())
                .build();
    }

    @Override
    public TaskResponse updateTask(Long taskId, TaskRequest taskRequest, User user) {
        Task task = taskRepository.findTaskByIdAndUserId(taskId, user.getId()).orElseThrow(() -> new ResourceNotFoundException("Todo not found"));

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setCompleted(task.isCompleted());

        task = taskRepository.save(task);

        return mapToResponse(task);
    }
}
