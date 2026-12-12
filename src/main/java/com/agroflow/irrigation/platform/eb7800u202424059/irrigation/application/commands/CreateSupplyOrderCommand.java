package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commands;

import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record CreateSupplyOrderCommand(
        Long stationId,
        String farmCode,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
}
