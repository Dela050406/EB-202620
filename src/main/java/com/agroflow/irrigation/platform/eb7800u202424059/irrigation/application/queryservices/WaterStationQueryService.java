package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;

public interface WaterStationQueryService {

    List<WaterStation> handle(GetAllWaterStationsQuery query);
}
