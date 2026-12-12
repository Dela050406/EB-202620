package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumePersistenceEmbeddable;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "supply_order")
@Getter
@Setter
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(length = 6, nullable = false)
    private String farmCode;

    @Embedded
    @AttributeOverride(name = "amount", column = @Column(name = "requested_volume_amount", precision = 15, scale = 2, nullable = false))
    @AttributeOverride(name = "unit", column = @Column(name = "requested_volume_unit", length = 3, nullable = false))
    private WaterVolumePersistenceEmbeddable requestedVolume;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
