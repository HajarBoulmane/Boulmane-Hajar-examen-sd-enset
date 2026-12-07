package net.hajar.transferservice.config;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.hajar.transferservice.command.commands.CreateTransferCommand;
import net.hajar.transferservice.command.commands.UpdateTransferStatusCommand;
import net.hajar.transferservice.enums.TransferStatus;
import net.hajar.transferservice.enums.TransferType;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Slf4j
@Configuration
@AllArgsConstructor
public class DataInitializer {

    private final CommandGateway commandGateway;

    @Bean
    CommandLineRunner initTransfers() {
        return args -> {
            safeSend(new CreateTransferCommand(
                    "transfer-001", "benef-001", "011780000012345678901234",
                    5000.0, "Loyer", new Date(), TransferType.NORMAL));

            safeSend(new CreateTransferCommand(
                    "transfer-002", "benef-002", "011780000012345678901234",
                    1500.0, "Remboursement", new Date(), TransferType.INSTANT));

            // un virement EXECUTED pour avoir des statuts variés
            safeSend(new UpdateTransferStatusCommand(
                    "transfer-001", TransferStatus.EXECUTED));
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