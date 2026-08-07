package com.mablewave.ticketing.service.impl;

import com.mablewave.ticketing.dto.request.StaffRequest;
import com.mablewave.ticketing.dto.response.StaffResponse;
import com.mablewave.ticketing.entity.Staff;
import com.mablewave.ticketing.entity.User;
import com.mablewave.ticketing.mapper.StaffMapper;
import com.mablewave.ticketing.repository.StaffRepository;
import com.mablewave.ticketing.repository.UserRepository;
import com.mablewave.ticketing.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository repository;
    private final UserRepository userRepository;
    private final StaffMapper mapper;

    @Override
    public StaffResponse createStaff(StaffRequest request) {

        Staff staff = mapper.toEntity(request);

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found."));

        staff.setUser(user);
        return mapper.toResponse(repository.save(staff));
    }

    @Override
    public StaffResponse getStaffById(Long id) {

        Staff staff = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found."));

        return mapper.toResponse(staff);
    }

    @Override
    public List<StaffResponse> getAllStaff() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public StaffResponse updateStaff(Long id,
                                     StaffRequest request) {

        Staff staff = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found."));

        mapper.updateEntity(request, staff);

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found."));

        staff.setUser(user);

        return mapper.toResponse(repository.save(staff));
    }

    @Override
    public void deleteStaff(Long id) {

        repository.deleteById(id);
    }
}