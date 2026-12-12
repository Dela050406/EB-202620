package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.exceptions;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.valueobjects.OrderRejection;
import lombok.Getter;

@Getter
public class OrderRejectedException extends RuntimeException {

    private final OrderRejection rejection;

    public OrderRejectedException(OrderRejection rejection) {
        super(rejection.name());
        this.rejection = rejection;
    }
}
