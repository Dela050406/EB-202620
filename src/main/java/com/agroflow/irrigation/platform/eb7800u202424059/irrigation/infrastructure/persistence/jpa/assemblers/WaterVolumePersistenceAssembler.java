package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumePersistenceEmbeddable;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;

public final class WaterVolumePersistenceAssembler {

    private WaterVolumePersistenceAssembler() {
    }

    public static WaterVolume toDomainFromPersistence(WaterVolumePersistenceEmbeddable embeddable) {
        return new WaterVolume(embeddable.getAmount(), embeddable.getUnit());
    }

    public static WaterVolumePersistenceEmbeddable toPersistenceFromDomain(WaterVolume volume) {
        return new WaterVolumePersistenceEmbeddable(volume.amount(), volume.unit());
    }
}
