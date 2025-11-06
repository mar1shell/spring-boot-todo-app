package me.mar1shell.springboottodoapp.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private Long userId;
}
