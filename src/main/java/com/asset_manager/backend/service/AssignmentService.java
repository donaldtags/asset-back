package com.asset_manager.backend.service;

import com.asset_manager.backend.entity.Assignment;
import com.asset_manager.backend.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public List<Assignment> getAll() {
        return assignmentRepository.findAll();
    }

    public Assignment getById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
    }

    public Assignment create(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    public Assignment update(Long id, Assignment updatedAssignment) {
        Assignment assignment = getById(id);
        assignment.setNotes(updatedAssignment.getNotes());
        assignment.setAssignedTo(updatedAssignment.getAssignedTo());
        assignment.setAssignedBy(updatedAssignment.getAssignedBy());
        assignment.setAsset(updatedAssignment.getAsset());
        return assignmentRepository.save(assignment);
    }

    public void delete(Long id) {
        assignmentRepository.deleteById(id);
    }

    public List<Assignment> getByAsset(Long assetId) {
        return assignmentRepository.findByAssetId(assetId);
    }
}
