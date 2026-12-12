package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.resources;

public record WaterStationResource(
        Long id,
        String stationCode,
        String locationCode,
        WaterVolumeResource availableVolume,
        Long activeOrderId,
        String stationStatus) {
}
