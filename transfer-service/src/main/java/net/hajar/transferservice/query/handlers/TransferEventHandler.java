package net.hajar.transferservice.query.handlers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.hajar.transferservice.events.TransferCreatedEvent;
import net.hajar.transferservice.events.TransferStatusUpdatedEvent;
import net.hajar.transferservice.query.entities.Transfer;
import net.hajar.transferservice.query.repository.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Slf4j
@Transactional
public class TransferEventHandler {
    private TransferRepository transferRepository;

    @EventHandler
    public void on(TransferCreatedEvent event) {
        log.info("Projection : TransferCreatedEvent");
        transferRepository.save(Transfer.builder()
                .id(event.getId())
                .beneficiaryId(event.getBeneficiaryId())
                .sourceRib(event.getSourceRib())
                .amount(event.getAmount())
                .description(event.getDescription())
                .date(event.getDate())
                .type(event.getType())
                .status(event.getStatus())
                .build());
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {
        log.info("Projection : TransferStatusUpdatedEvent");
        Transfer transfer = transferRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
        transfer.setStatus(event.getNewStatus());
        transferRepository.save(transfer);
    }
}
