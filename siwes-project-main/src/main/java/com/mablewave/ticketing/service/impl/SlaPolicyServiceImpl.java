package com.mablewave.ticketing.service.impl;


import com.mablewave.ticketing.dto.request.SlaPolicyRequest;
import com.mablewave.ticketing.dto.response.SlaPolicyResponse;
import com.mablewave.ticketing.entity.Category;
import com.mablewave.ticketing.entity.Priority;
import com.mablewave.ticketing.entity.SlaPolicy;
import com.mablewave.ticketing.mapper.SlaPolicyMapper;
import com.mablewave.ticketing.repository.CategoryRepository;
import com.mablewave.ticketing.repository.PriorityRepository;
import com.mablewave.ticketing.repository.SlaPolicyRepository;
import com.mablewave.ticketing.service.SlaPolicyService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SlaPolicyServiceImpl implements SlaPolicyService {


    private final SlaPolicyRepository slaPolicyRepository;

    private final SlaPolicyMapper slaPolicyMapper;

    private final PriorityRepository priorityRepository;

    private final CategoryRepository categoryRepository;



    @Override
    public SlaPolicyResponse create(SlaPolicyRequest request) {


        if(slaPolicyRepository.existsByNameIgnoreCase(request.getName())){

            throw new RuntimeException(
                    "SLA policy name already exists"
            );
        }


        SlaPolicy policy =
                slaPolicyMapper.toEntity(request);



        setRelationships(request, policy);



        SlaPolicy saved =
                slaPolicyRepository.save(policy);



        return slaPolicyMapper.toResponse(saved);
    }



    @Override
    public SlaPolicyResponse getById(Long id) {


        SlaPolicy policy =
                slaPolicyRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "SLA Policy not found"
                        )
                );


        return slaPolicyMapper.toResponse(policy);
    }




    @Override
    public List<SlaPolicyResponse> getAll() {


        return slaPolicyRepository.findAll()
                .stream()
                .map(slaPolicyMapper::toResponse)
                .toList();
    }





    @Override
    public List<SlaPolicyResponse> getActivePolicies() {


        return slaPolicyRepository.findByActiveTrue()
                .stream()
                .map(slaPolicyMapper::toResponse)
                .toList();
    }





    @Override
    public SlaPolicyResponse update(
            Long id,
            SlaPolicyRequest request
    ){

        SlaPolicy policy =
                slaPolicyRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "SLA Policy not found"
                        )
                );
        SlaPolicy existing = slaPolicyRepository
                .findByNameIgnoreCase(request.getName())
                .orElse(null);

        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("SLA policy already exists.");
        }



        slaPolicyMapper.updateEntity(
                request,
                policy
        );


        setRelationships(request, policy);



        SlaPolicy updated =
                slaPolicyRepository.save(policy);



        return slaPolicyMapper.toResponse(updated);
    }





    @Override
    public void delete(Long id) {


        SlaPolicy policy =
                slaPolicyRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "SLA Policy not found"
                        )
                );


        slaPolicyRepository.delete(policy);
    }





    @Override
    public List<SlaPolicyResponse> findByPriority(Long priorityId){


        return slaPolicyRepository
                .findByPriorityId(priorityId)
                .stream()
                .map(slaPolicyMapper::toResponse)
                .toList();
    }





    @Override
    public List<SlaPolicyResponse> findByCategory(Long categoryId){


        return slaPolicyRepository
                .findByCategoryId(categoryId)
                .stream()
                .map(slaPolicyMapper::toResponse)
                .toList();
    }





    private void setRelationships(
            SlaPolicyRequest request,
            SlaPolicy policy
    ){


        if(request.getPriorityId()!=null){

            Priority priority =
                    priorityRepository.findById(
                            request.getPriorityId()
                    )
                    .orElseThrow(
                            () -> new RuntimeException(
                                    "Priority not found"
                            )
                    );


            policy.setPriority(priority);
        }



        if(request.getCategoryId()!=null){


            Category category =
                    categoryRepository.findById(
                            request.getCategoryId()
                    )
                    .orElseThrow(
                            () -> new RuntimeException(
                                    "Category not found"
                            )
                    );


            policy.setCategory(category);
        }

    }

}