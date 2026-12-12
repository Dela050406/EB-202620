package com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.assemblers.SupplyOrderPersistenceAssembler;
import com.agroflow.irrigation.platform.eb7800u202424059.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import com.agroflow.irrigation.platform.eb7800u202424059.shared.infrastructure.events.DomainEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {

    private final SupplyOrderPersistenceRepository supplyOrderPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        boolean isNew = supplyOrder.getId() == null;
        var entity = supplyOrderPersistenceRepository.save(
                SupplyOrderPersistenceAssembler.toPersistenceFromDomain(supplyOrder));
        var saved = SupplyOrderPersistenceAssembler.toDomainFromPersistence(entity);
        if (isNew) {
            saved.onCreated();
            domainEventPublisher.publishAndClearEvents(saved);
        }
        return saved;
    }
}
