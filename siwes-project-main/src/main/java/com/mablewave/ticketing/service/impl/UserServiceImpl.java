package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.UserRequest;
import com.mablewave.ticketing.dto.response.UserResponse;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.UserMapper;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Override
    public UserResponse createUser(UserRequest request) {

        if (repository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new RuntimeException("User already exists.");
        }

        User user = mapper.toEntity(request);

        user.setPassword(request.getPassword());

        return mapper.toResponse(repository.save(user));
    }

    @Override
    public UserResponse getUserById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));

        return mapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {

        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));

        mapper.updateEntity(request, user);

        return mapper.toResponse(repository.save(user));
    }

    @Override
    public void deleteUser(Long id) {

        repository.deleteById(id);
    }
}