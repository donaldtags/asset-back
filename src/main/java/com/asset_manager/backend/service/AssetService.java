package com.asset_manager.backend.service;

import com.asset_manager.backend.entity.Asset;
import com.asset_manager.backend.repository.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository assetRepository;

    public List<Asset> getAll() {
        return assetRepository.findAll();
    }

    public Asset getById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));
    }

    public Asset create(Asset asset) {
        return assetRepository.save(asset);
    }

    public Asset update(Long id, Asset updatedAsset) {
        Asset asset = getById(id);
        asset.setName(updatedAsset.getName());
        asset.setDescription(updatedAsset.getDescription());
        asset.setCategory(updatedAsset.getCategory());
        asset.setLocation(updatedAsset.getLocation());
        asset.setStatus(updatedAsset.getStatus());
        asset.setAssignedTo(updatedAsset.getAssignedTo());
        return assetRepository.save(asset);
    }

    public void delete(Long id) {
        assetRepository.deleteById(id);
    }
}
