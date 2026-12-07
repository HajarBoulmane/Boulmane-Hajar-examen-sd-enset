package net.hajar.transferservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.transferservice.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTransferStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private TransferStatus newStatus;
}
