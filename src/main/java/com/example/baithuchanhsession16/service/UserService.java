package com.example.baithuchanhsession16.service;

import com.example.baithuchanhsession16.entity.User;
import com.example.baithuchanhsession16.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getOrCreateGuestUser() {
        return userRepository.findByUsername("guest").orElseGet(() -> {
            User guest = User.builder()
                    .username("guest")
                    .password("nopassword")
                    .fullName("Guest User")
                    .role("USER")
                    .build();
            return userRepository.save(guest);
        });
    }
}
