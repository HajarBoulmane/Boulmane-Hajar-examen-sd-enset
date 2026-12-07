package net.hajar.beneficiaryservice.query.handlers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.hajar.beneficiaryservice.commonapi.events.BeneficiaryCreatedEvent;
import net.hajar.beneficiaryservice.query.entities.Beneficiary;
import net.hajar.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Slf4j
@Transactional
public class BeneficiaryEventHandler {
    private BeneficiaryRepository beneficiaryRepository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("Projection : BeneficiaryCreatedEvent");
        beneficiaryRepository.save(Beneficiary.builder()
                .id(event.getId())
                .name(event.getName())
                .firstName(event.getFirstName())
                .rib(event.getRib())
                .personType(event.getPersonType())
                .build());
    }
}
