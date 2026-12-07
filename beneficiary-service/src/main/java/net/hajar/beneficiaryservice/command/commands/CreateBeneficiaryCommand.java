package net.hajar.beneficiaryservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;
}
