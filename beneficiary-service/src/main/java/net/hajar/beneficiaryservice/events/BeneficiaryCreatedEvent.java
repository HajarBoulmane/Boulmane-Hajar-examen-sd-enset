package net.hajar.beneficiaryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.beneficiaryservice.enums.PersonType;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryCreatedEvent {
    private String id;
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;
}
