package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record WaterVolumeResource(
        @NotNull(message = "{validation.not-null}")
        @Schema(example = "18.5")
        BigDecimal amount,

        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "M3|L", message = "{validation.volume.unit.invalid}")
        @Schema(example = "M3", allowableValues = {"M3", "L"})
        String unit) {
}
