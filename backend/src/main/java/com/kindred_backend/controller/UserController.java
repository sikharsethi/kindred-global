package com.kindred_backend.controller;

import com.kindred_backend.dto.CreateUserRequest;
import com.kindred_backend.dto.UserResponse;
import com.kindred_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.kindred_backend.config.WebSocketPresenceListener;
import java.util.Set;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {
    private final WebSocketPresenceListener presenceListener;

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }
    @GetMapping("/online")
    public List<UserResponse> getOnlineUsers() {
        Set<Long> onlineIds = presenceListener.getOnlineUserIds();
        return userService.getAllUsers().stream()
                .filter(u -> onlineIds.contains(u.id()))
                .toList();
    }
}