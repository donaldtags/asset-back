
package com.asset_manager.backend.mapper;

import com.asset_manager.backend.dto.DepartmentDto;
import com.asset_manager.backend.entity.Department;

public class DepartmentMapper {
    public static DepartmentDto toDto(Department department) {
        DepartmentDto dto = new DepartmentDto();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setCreatedAt(department.getCreatedAt());
        dto.setUpdatedAt(department.getUpdatedAt());
        if (department.getCreatedBy() != null)
            dto.setCreatedById(department.getCreatedBy().getId());
        return dto;
    }

    public static Department toEntity(DepartmentDto dto) {
        Department department = new Department();
        department.setId(dto.getId());
        department.setName(dto.getName());
        department.setCreatedAt(dto.getCreatedAt());
        department.setUpdatedAt(dto.getUpdatedAt());
        return department;
    }
}

