package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.resources.WaterVolumeResource;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;

public final class WaterVolumeResourceAssembler {

    private WaterVolumeResourceAssembler() {
    }

    public static WaterVolume toValueObjectFromResource(WaterVolumeResource resource) {
        return new WaterVolume(resource.amount(), VolumeUnit.valueOf(resource.unit()));
    }

    public static WaterVolumeResource toResourceFromValueObject(WaterVolume volume) {
        return new WaterVolumeResource(volume.amount(), volume.unit().name());
    }
}
