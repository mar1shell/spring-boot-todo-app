package me.mar1shell.springboottodoapp.service;

import lombok.RequiredArgsConstructor;
import me.mar1shell.springboottodoapp.dto.request.RegisterRequest;
import me.mar1shell.springboottodoapp.model.User;
import me.mar1shell.springboottodoapp.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserManager implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username is already taken");
        }

        User newUser = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .build();

        return userRepository.save(newUser);
    }

    @Override
    public User getUserFromDetails(UserDetails userDetails) {
        if (userDetails instanceof User) {
            return (User) userDetails;
        }


        return userRepository.findByUsername(userDetails.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
