package net.hajar.transferservice.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.hajar.transferservice.command.commands.CreateTransferCommand;
import net.hajar.transferservice.command.commands.UpdateTransferStatusCommand;
import net.hajar.transferservice.enums.TransferStatus;
import net.hajar.transferservice.enums.TransferType;
import net.hajar.transferservice.events.TransferCreatedEvent;
import net.hajar.transferservice.events.TransferStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.Date;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

@Aggregate
@Slf4j
public class TransferAggregate {
    @AggregateIdentifier
    private String transferId;
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;

    // Transitions d'état autorisées (règles métier) : seul PENDING peut évoluer
    private static final Map<TransferStatus, Set<TransferStatus>> ALLOWED_TRANSITIONS = Map.of(
            TransferStatus.PENDING, EnumSet.of(TransferStatus.EXECUTED, TransferStatus.REJECTED, TransferStatus.CANCELED),
            TransferStatus.EXECUTED, EnumSet.noneOf(TransferStatus.class),
            TransferStatus.REJECTED, EnumSet.noneOf(TransferStatus.class),
            TransferStatus.CANCELED, EnumSet.noneOf(TransferStatus.class)
    );

    public TransferAggregate() {
        // requis par Axon
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        log.info("CreateTransferCommand received");
        if (command.getAmount() <= 100)
            throw new IllegalArgumentException("Le montant doit être strictement supérieur à 100 DH");
        if (getAccountBalance(command.getSourceRib()) < command.getAmount())
            throw new IllegalArgumentException("Solde insuffisant pour le compte " + command.getSourceRib());

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                TransferStatus.PENDING
        ));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        log.info("TransferCreatedEvent occurred");
        this.transferId = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.sourceRib = event.getSourceRib();
        this.amount = event.getAmount();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.status = event.getStatus();
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {
        log.info("UpdateTransferStatusCommand received");
        if (!ALLOWED_TRANSITIONS.get(this.status).contains(command.getNewStatus()))
            throw new IllegalStateException(
                    "Transition interdite : " + this.status + " -> " + command.getNewStatus());

        AggregateLifecycle.apply(new TransferStatusUpdatedEvent(
                command.getId(), this.status, command.getNewStatus()));
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        log.info("TransferStatusUpdatedEvent occurred");
        this.status = event.getNewStatus();
    }

    // Simule la vérification du solde (POC) : les RIB finissant par 99 ont 500 DH, les autres 100000 DH
    private double getAccountBalance(String rib) {
        return (rib != null && rib.endsWith("99")) ? 500 : 100000;
    }
}
