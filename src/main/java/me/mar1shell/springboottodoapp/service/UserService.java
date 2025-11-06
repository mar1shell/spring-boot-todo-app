package me.mar1shell.springboottodoapp.service;

import me.mar1shell.springboottodoapp.dto.request.RegisterRequest;
import me.mar1shell.springboottodoapp.model.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {
    User registerUser(RegisterRequest registerRequest);
    User getUserFromDetails(UserDetails userDetails);
}
