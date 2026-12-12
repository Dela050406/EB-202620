package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent(
        Long stationId,
        Long orderId,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
}
