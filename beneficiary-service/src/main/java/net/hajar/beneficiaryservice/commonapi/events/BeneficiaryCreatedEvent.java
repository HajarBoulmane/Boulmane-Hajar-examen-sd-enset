package net.hajar.beneficiaryservice.commonapi.events;

import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.enums.PersonType;

@Getter
@NoArgsConstructor
public class BeneficiaryCreatedEvent extends BaseEvent<String> {
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;

    public BeneficiaryCreatedEvent(String id, String name, String firstName, String rib, PersonType personType) {
        super(id);
        this.name = name;
        this.firstName = firstName;
        this.rib = rib;
        this.personType = personType;
    }
}
