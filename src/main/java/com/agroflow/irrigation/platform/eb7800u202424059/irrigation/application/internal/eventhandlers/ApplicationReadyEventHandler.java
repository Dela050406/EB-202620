package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commandservices.WaterStationCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final WaterStationCommandService waterStationCommandService;

    @EventListener
    public void on(ApplicationReadyEvent event) {
        waterStationCommandService.handle(new SeedWaterStationsCommand());
    }
}
