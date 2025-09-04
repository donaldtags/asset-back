package com.asset_manager.backend.controller;

import com.asset_manager.backend.entity.Status;
import com.asset_manager.backend.service.StatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statuses")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class StatusController {

    private final StatusService statusService;

    @GetMapping
    public List<Status> getAll() {
        return statusService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Status> getById(@PathVariable Long id) {
        return ResponseEntity.ok(statusService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Status> create(@RequestBody Status status) {
        return ResponseEntity.ok(statusService.create(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Status> update(@PathVariable Long id, @RequestBody Status status) {
        return ResponseEntity.ok(statusService.update(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        statusService.delete(id);
        return ResponseEntity.ok().build();
    }
}
