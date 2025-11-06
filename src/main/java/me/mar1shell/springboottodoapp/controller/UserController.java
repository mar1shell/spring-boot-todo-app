package me.mar1shell.springboottodoapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.RegisterRequest;
import me.mar1shell.springboottodoapp.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        userService.registerUser(registerRequest);

        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    }
}
