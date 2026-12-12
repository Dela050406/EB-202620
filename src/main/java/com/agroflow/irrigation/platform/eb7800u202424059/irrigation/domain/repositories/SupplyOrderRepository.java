package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.SupplyOrder;

public interface SupplyOrderRepository {

    SupplyOrder save(SupplyOrder supplyOrder);

}
