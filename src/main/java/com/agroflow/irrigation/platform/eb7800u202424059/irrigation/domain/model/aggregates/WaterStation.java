package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.exceptions.OrderRejectedException;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.valueobjects.OrderRejection;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.valueobjects.StationStatus;
import lombok.Getter;

import java.util.Optional;
import java.util.regex.Pattern;

@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("AF-\\d{6}");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;
    private final Long version;

    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume) {
        this(null, stationCode, locationCode, availableVolume, null, null);
    }

    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume,
                        Long activeOrderId, Long version) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("station code invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("location code required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("volume amount required");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public StationStatus getStationStatus() {
        return availableVolume.isPositive() && activeOrderId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public Optional<OrderRejection> findRejectionFor(WaterVolume requested) {
        if (!isEligibleForSupply()) return Optional.of(OrderRejection.STATION_UNAVAILABLE);
        if (!availableVolume.hasSameUnit(requested)) return Optional.of(OrderRejection.UNIT_MISMATCH);
        if (requested.exceeds(availableVolume)) return Optional.of(OrderRejection.INSUFFICIENT_VOLUME);
        return Optional.empty();
    }
    public boolean hasProcessed(Long orderId) {
        return orderId.equals(activeOrderId);
    }

    public void assignOrder(Long orderId, WaterVolume requested) {
        findRejectionFor(requested).ifPresent(rejection -> {
            throw new OrderRejectedException(rejection);
        });
        availableVolume = availableVolume.subtract(requested);
        activeOrderId = orderId;
    }
}
