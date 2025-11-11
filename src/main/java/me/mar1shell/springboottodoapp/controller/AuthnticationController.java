package me.mar1shell.springboottodoapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.LoginRequest;
import me.mar1shell.springboottodoapp.dto.request.RegisterRequest;
import me.mar1shell.springboottodoapp.dto.response.LoginResponse;
import me.mar1shell.springboottodoapp.dto.response.RegisterResponse;
import me.mar1shell.springboottodoapp.exception.ResourceAlreadyExistsException;
import me.mar1shell.springboottodoapp.model.User;
import me.mar1shell.springboottodoapp.service.AuthenticationService;
import me.mar1shell.springboottodoapp.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthnticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<RegisterResponse> signup(@Valid @RequestBody RegisterRequest registerRequest) throws ResourceAlreadyExistsException {
        RegisterResponse registerResponse = authenticationService.register(registerRequest);

        return ResponseEntity.ok(registerResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        User authenticatedUser = authenticationService.authenticate(loginRequest);

        String token =  jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = LoginResponse.builder()
                .token(token)
                .expiresIn(jwtService.getExpirationTime())
                .build();

        return ResponseEntity.ok(loginResponse);
    }

}
