package com.kindred_backend.service;

import com.kindred_backend.dto.CreateUserRequest;
import com.kindred_backend.dto.UserResponse;
import com.kindred_backend.entity.User;
import com.kindred_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(CreateUserRequest req) {
        if (userRepository.findByEmail(req.email()).isPresent()) {
            throw new IllegalArgumentException("Email already registered: " + req.email());
        }

        User user = User.builder()
                .name(req.name())
                .email(req.email())
                .age(req.age())
                .city(req.city())
                .country(req.country())
                .region(req.region())
                .timezone(req.timezone())
                .connectionGoal(req.connectionGoal())
                .bio(req.bio())
                .interests(req.interests() != null ? req.interests() : new HashSet<>())
                .nativeLanguage(req.nativeLanguage())
                .learningLanguage(req.learningLanguage())
                .build();

        return UserResponse.from(userRepository.save(user), null);
    }

    @Transactional(readOnly = true)
    public User getEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        return UserResponse.from(getEntityById(id), null);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> UserResponse.from(u, null))
                .toList();
    }
}