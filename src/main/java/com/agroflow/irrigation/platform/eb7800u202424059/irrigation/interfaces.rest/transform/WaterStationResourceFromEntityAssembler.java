package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.transform.WaterVolumeResourceAssembler;

public final class WaterStationResourceFromEntityAssembler {

    private WaterStationResourceFromEntityAssembler() {
    }

    public static WaterStationResource toResourceFromEntity(WaterStation waterStation) {
        return new WaterStationResource(waterStation.getId(), waterStation.getStationCode(), waterStation.getLocationCode(),
                WaterVolumeResourceAssembler.toResourceFromValueObject(waterStation.getAvailableVolume()),
                waterStation.getActiveOrderId(), waterStation.getStationStatus().name());
    }
}
