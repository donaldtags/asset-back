package com.asset_manager.backend.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DepartmentDto {
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdById;
    private Long managerId;
    private String managerName;
    private String createdByName;

}