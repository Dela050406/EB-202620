package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commands.SeedWaterStationsCommand;

public interface WaterStationCommandService {

    void handle(SeedWaterStationsCommand command);
}
