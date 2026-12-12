package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.repositories.WaterStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WaterStationQueryServiceImpl implements WaterStationQueryService {

    private final WaterStationRepository waterStationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }
}
