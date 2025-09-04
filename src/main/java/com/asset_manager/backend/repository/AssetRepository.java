package com.asset_manager.backend.repository;

import com.asset_manager.backend.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    long countByAssignedToIsNotNull();

    long countByStatus_NameIgnoreCase(String pending);
    long count();


}
