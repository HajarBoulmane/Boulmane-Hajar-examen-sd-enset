package net.hajar.beneficiaryservice.config;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.hajar.beneficiaryservice.command.commands.CreateBeneficiaryCommand;
import net.hajar.beneficiaryservice.enums.PersonType;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// importe ici ta CreateBeneficiaryCommand et ton enum PersonType

@Slf4j
@Configuration
@AllArgsConstructor
public class DataInitializer {

    private final CommandGateway commandGateway;

    @Bean
    CommandLineRunner initBeneficiaries() {
        return args -> {
            safeSend(new CreateBeneficiaryCommand(
                    "benef-001", "Alaoui", "Omar",
                    "011780000012345678901234", PersonType.PHYSICAL));

            safeSend(new CreateBeneficiaryCommand(
                    "benef-002", "Bennani", "Salma",
                    "022780000098765432109876", PersonType.PHYSICAL));

            safeSend(new CreateBeneficiaryCommand(
                    "benef-003", "Atlas Menara SARL", "-",
                    "033780000011122233344455", PersonType.MORAL));
        };
    }

    private void safeSend(Object command) {
        try {
            commandGateway.sendAndWait(command);
        } catch (Exception e) {
            log.warn("Commande ignorée (déjà exécutée ?) : {}", e.getMessage());
        }
    }
}