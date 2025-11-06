package me.mar1shell.springboottodoapp.repository;

import me.mar1shell.springboottodoapp.model.Task;
import me.mar1shell.springboottodoapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);

    List<Task> findByUserId(Long userId);

    Optional<Task> findTaskByIdAndUserId(Long taskId, Long userId);
}
