package me.mar1shell.springboottodoapp.service;

import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.LoginRequest;
import me.mar1shell.springboottodoapp.dto.request.RegisterRequest;
import me.mar1shell.springboottodoapp.dto.response.RegisterResponse;
import me.mar1shell.springboottodoapp.exception.ResourceAlreadyExistsException;
import me.mar1shell.springboottodoapp.model.User;
import me.mar1shell.springboottodoapp.repository.UserRepository;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final org.springframework.security.authentication.AuthenticationManager authenticationManager;

    public RegisterResponse register(RegisterRequest registerRequest) throws ResourceAlreadyExistsException {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new ResourceAlreadyExistsException("Username already exists");
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .build();

        user = userRepository.save(user);

        return mapToRegisterResponse(user);
    }

    public User authenticate(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        return userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }

    public RegisterResponse mapToRegisterResponse(User user) {
        return RegisterResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .build();
    }

    public User getUserFromDetails(UserDetails userDetails) {
        if (userDetails instanceof User) {
            return (User) userDetails;
        }


        return userRepository.findByUsername(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
