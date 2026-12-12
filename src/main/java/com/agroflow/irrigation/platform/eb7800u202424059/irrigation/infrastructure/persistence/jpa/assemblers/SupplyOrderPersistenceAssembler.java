package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;

public final class SupplyOrderPersistenceAssembler {

    private SupplyOrderPersistenceAssembler() {
    }

    public static SupplyOrder toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        return new SupplyOrder(entity.getId(), entity.getStationId(), entity.getFarmCode(),
                WaterVolumePersistenceAssembler.toDomainFromPersistence(entity.getRequestedVolume()),
                entity.getOrderStatus(), entity.getRequestedAt());
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(SupplyOrder order) {
        var entity = new SupplyOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setStationId(order.getStationId());
        entity.setFarmCode(order.getFarmCode());
        entity.setRequestedVolume(
                WaterVolumePersistenceAssembler.toPersistenceFromDomain(order.getRequestedVolume()));
        entity.setOrderStatus(order.getOrderStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;
    }
}
