/*

package com.asset_manager.backend.controller;

import com.asset_manager.backend.repository.AssetRepository;
import com.asset_manager.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.sql.ast.tree.update.Assignment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// DashboardController.java
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final AssetRepository assetRepository;
    private final UserRepository userRepository;

    @GetMapping("/stats")
    public ResponseEntity<?> getDashboardStats() {
        long totalAssets = assetRepository.count();
        long allocated = assetRepository.countByAssignedToIsNotNull();
        long pending = assetRepository.countByStatus_NameIgnoreCase("Pending");
        long totalUsers = userRepository.count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("totalAssets", totalAssets);
        stats.put("allocated", allocated);
        stats.put("pending", pending);
        stats.put("totalUsers", totalUsers);



        return ResponseEntity.ok(stats);

    }

}

*/


package com.asset_manager.backend.controller;

import com.asset_manager.backend.entity.Assignment;
import com.asset_manager.backend.repository.AssignmentRepository;
import com.asset_manager.backend.repository.AssetRepository;
import com.asset_manager.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final AssetRepository assetRepository;
    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository; // ✅ FIXED: Added missing repo

    @GetMapping("/stats")
    public ResponseEntity<?> getDashboardStats() {
        long totalAssets = assetRepository.count();
        long allocated = assetRepository.countByAssignedToIsNotNull();
        long pending = assetRepository.countByStatus_NameIgnoreCase("Pending");
        long totalUsers = userRepository.count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("totalAssets", totalAssets);
        stats.put("allocated", allocated);
        stats.put("pending", pending);
        stats.put("totalUsers", totalUsers);

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/latest")
    public ResponseEntity<List<Map<String, Object>>> getLatestAssignments() {
        List<Assignment> assignments = assignmentRepository.findTop5ByOrderByAssignedAtDesc();

        List<Map<String, Object>> latest = assignments.stream().map(a -> {
            Map<String, Object> data = new HashMap<>();
            data.put("id", a.getId());
            data.put("assetName", a.getAsset().getName());
            data.put("assignedTo", a.getAssignedTo().getFirstName() + " " + a.getAssignedBy().getLastName());
            data.put("assignedAt", a.getAssignedAt());
            return data;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(latest);
    }
}
