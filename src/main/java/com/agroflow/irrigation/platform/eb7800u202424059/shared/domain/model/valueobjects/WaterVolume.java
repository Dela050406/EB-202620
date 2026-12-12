package com.agroflow.irrigation.platform.eb7800u202424059.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record WaterVolume(BigDecimal amount, VolumeUnit unit) {

    private static final int DECIMALS = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    public WaterVolume {
        if (amount == null) throw new IllegalArgumentException("Volume Amount Required");
        if (unit == null) throw new IllegalArgumentException("Volume Unit Invalid");
        if (amount.signum() < 0) throw new IllegalArgumentException("Volume amount negative");
        var significant = amount.stripTrailingZeros();
        if (significant.scale() > DECIMALS || (long) significant.precision() - significant.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Volume amount precision");
        }
        amount = amount.setScale(DECIMALS, RoundingMode.UNNECESSARY);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnit(WaterVolume other) {
        return unit == other.unit;
    }

    public boolean exceeds(WaterVolume other) {
        return amount.compareTo(other.amount) > 0;
    }

    public WaterVolume subtract(WaterVolume other) {
        if (!hasSameUnit(other)) throw new IllegalArgumentException("Volume Unit mismatch");
        return new WaterVolume(amount.subtract(other.amount), unit);
    }
}
