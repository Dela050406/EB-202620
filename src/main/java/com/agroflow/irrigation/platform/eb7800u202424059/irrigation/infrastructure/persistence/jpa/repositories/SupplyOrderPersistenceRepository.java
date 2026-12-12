package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplyOrderPersistenceRepository extends JpaRepository<SupplyOrderPersistenceEntity, Long> {
}
