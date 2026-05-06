package com.example.EEIC.Service;

import com.example.EEIC.Entities.User;
import com.example.EEIC.Repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    public User getCurrentUser()
    {
        var authenticate = SecurityContextHolder.getContext().getAuthentication();
        var userEmailId = (Long)authenticate.getPrincipal();
        System.out.println(userEmailId);
        return userRepository.findById(userEmailId).orElse(null);
    }
}
