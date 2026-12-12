package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;

public final class WaterStationPersistenceAssembler {

    private WaterStationPersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        return new WaterStation(entity.getId(), entity.getStationCode(), entity.getLocationCode(),
                WaterVolumePersistenceAssembler.toDomainFromPersistence(entity.getAvailableVolume()),
                entity.getActiveOrderId(), entity.getVersion());
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation waterStation) {
        var entity = new WaterStationPersistenceEntity();
        entity.setId(waterStation.getId());
        entity.setStationCode(waterStation.getStationCode());
        entity.setLocationCode(waterStation.getLocationCode());
        entity.setAvailableVolume(
                WaterVolumePersistenceAssembler.toPersistenceFromDomain(waterStation.getAvailableVolume()));
        entity.setActiveOrderId(waterStation.getActiveOrderId());
        entity.setVersion(waterStation.getVersion());
        return entity;
    }
}
