package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.commandservices.WaterStationCommandService;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WaterStationCommandServiceImpl implements WaterStationCommandService {

    private final WaterStationRepository waterStationRepository;

    @Override
    @Transactional
    public void handle(SeedWaterStationsCommand command) {
        if (!waterStationRepository.isEmpty()) return;
        List.of(
                station("AF-310001", "ICA01", "75", VolumeUnit.M3),
                station("AF-310002", "ICA02", "95000", VolumeUnit.L),
                station("AF-310003", "ICA03", "0", VolumeUnit.M3),
                station("AF-310004", "ICA04", "42.75", VolumeUnit.M3)
        ).forEach(waterStationRepository::save);
    }

    private WaterStation station(String stationCode, String locationCode, String amount, VolumeUnit unit) {
        return new WaterStation(stationCode, locationCode, new WaterVolume(new BigDecimal(amount), unit));
    }
}
