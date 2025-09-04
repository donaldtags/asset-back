package com.asset_manager.backend.service;

import com.asset_manager.backend.entity.Status;
import com.asset_manager.backend.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository statusRepository;

    public List<Status> getAll() {
        return statusRepository.findAll();
    }

    public Status getById(Long id) {
        return statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Status not found"));
    }

    public Status create(Status status) {
        return statusRepository.save(status);
    }

    public Status update(Long id, Status updatedStatus) {
        Status status = getById(id);
        status.setName(updatedStatus.getName());
        return statusRepository.save(status);
    }

    public void delete(Long id) {
        statusRepository.deleteById(id);
    }
}
