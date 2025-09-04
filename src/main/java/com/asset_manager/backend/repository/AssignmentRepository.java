package com.asset_manager.backend.repository;

import com.asset_manager.backend.entity.Assignment;
import jakarta.persistence.Column;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByAssetId(Long assetId);

    List<Assignment> findTop5ByOrderByAssignedAtDesc();
    long count();
    @Column(name = "status")
    String status = "";

}
