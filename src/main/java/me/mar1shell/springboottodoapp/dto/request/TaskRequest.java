package me.mar1shell.springboottodoapp.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskRequest {
    @NotBlank
    private String title;

    private boolean completed;

    private String description;
}
