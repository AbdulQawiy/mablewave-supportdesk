package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.UserRequest;
import com.mablewave.ticketing.dto.response.UserResponse;
import com.mablewave.ticketing.entity.User;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public User toEntity(UserRequest request) {

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setStatus(request.getStatus());

        return user;
    }

    public UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setStatus(user.getStatus());
        response.setLastLoginAt(user.getLastLoginAt());
        response.setPasswordChangedAt(user.getPasswordChangedAt());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());

        if (user.getRoles() != null) {
            response.setRoles(
                    user.getRoles()
                            .stream()
                            .map(role -> role.getName())
                            .collect(Collectors.toSet())
            );
        }

        return response;
    }

    public void updateEntity(UserRequest request, User user) {

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setStatus(request.getStatus());
    }
}