package net.hajar.beneficiaryservice.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.hajar.beneficiaryservice.commonapi.commands.CreateBeneficiaryCommand;
import net.hajar.beneficiaryservice.commonapi.enums.PersonType;
import net.hajar.beneficiaryservice.commonapi.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String beneficiaryId;
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;

    public BeneficiaryAggregate() {
        // requis par Axon
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        log.info("CreateBeneficiaryCommand received");
        if (command.getName() == null || command.getName().isBlank())
            throw new IllegalArgumentException("Le nom est obligatoire");
        if (command.getFirstName() == null || command.getFirstName().isBlank())
            throw new IllegalArgumentException("Le prénom est obligatoire");
        if (command.getPersonType() == null)
            throw new IllegalArgumentException("Le type de personne est obligatoire");
        if (!isRibValid(command.getRib()))
            throw new IllegalArgumentException("RIB invalide : " + command.getRib());

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getName(),
                command.getFirstName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("BeneficiaryCreatedEvent occurred");
        this.beneficiaryId = event.getId();
        this.name = event.getName();
        this.firstName = event.getFirstName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }

    // simule la réponse du service REST de validation du RIB (POC) : 24 chiffres
    private boolean isRibValid(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
