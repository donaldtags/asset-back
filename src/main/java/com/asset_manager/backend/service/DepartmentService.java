/*
package com.asset_manager.backend.service;

import com.asset_manager.backend.dto.DepartmentDto;
import com.asset_manager.backend.entity.Department;
import com.asset_manager.backend.entity.User;

import com.asset_manager.backend.mapper.DepartmentMapper;
import com.asset_manager.backend.repository.DepartmentRepository;
import com.asset_manager.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    public List<DepartmentDto> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::toDto)
                .collect(Collectors.toList());
    }

    public DepartmentDto getById(Long id) {
        return departmentRepository.findById(id)
                .map(DepartmentMapper::toDto)
                .orElse(null);
    }

    public DepartmentDto create(DepartmentDto dto) {
        Department department = DepartmentMapper.toEntity(dto);
        if (dto.getCreatedById() != null) {
            User user = userRepository.findById(dto.getCreatedById()).orElse(null);
            department.setCreatedBy(user);
        }
        department.setCreatedAt(LocalDateTime.now());
        department.setUpdatedAt(LocalDateTime.now());
        return DepartmentMapper.toDto(departmentRepository.save(department));
    }

    public DepartmentDto update(Long id, DepartmentDto dto) {
        return departmentRepository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setUpdatedAt(LocalDateTime.now());
            return DepartmentMapper.toDto(departmentRepository.save(existing));
        }).orElse(null);
    }

    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}*/


package com.asset_manager.backend.service;

import com.asset_manager.backend.dto.DepartmentDto;
import com.asset_manager.backend.entity.Department;
import com.asset_manager.backend.entity.User;
import com.asset_manager.backend.mapper.DepartmentMapper;
import com.asset_manager.backend.repository.DepartmentRepository;
import com.asset_manager.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    public List<DepartmentDto> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentMapper::toDto)
                .collect(Collectors.toList());
    }

    public DepartmentDto getById(Long id) {
        return departmentRepository.findById(id)
                .map(DepartmentMapper::toDto)
                .orElse(null);
    }

    public DepartmentDto create(DepartmentDto dto) {
        Department department = DepartmentMapper.toEntity(dto);

        // Set creator
        if (dto.getCreatedById() != null) {
            User creator = userRepository.findById(dto.getCreatedById()).orElse(null);
            department.setCreatedBy(creator);
        }

        // Set manager
        if (dto.getManagerId() != null) {
            User manager = userRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new RuntimeException("Manager user not found"));
            department.setManager(manager);
        }

        department.setCreatedAt(LocalDateTime.now());
        department.setUpdatedAt(LocalDateTime.now());

        return DepartmentMapper.toDto(departmentRepository.save(department));
    }

    public DepartmentDto update(Long id, DepartmentDto dto) {
        return departmentRepository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setUpdatedAt(LocalDateTime.now());

            // Update manager if provided
            if (dto.getManagerId() != null) {
                User manager = userRepository.findById(dto.getManagerId())
                        .orElseThrow(() -> new RuntimeException("Manager user not found"));
                existing.setManager(manager);
            } else {
                existing.setManager(null);
            }

            return DepartmentMapper.toDto(departmentRepository.save(existing));
        }).orElse(null);
    }

    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}
