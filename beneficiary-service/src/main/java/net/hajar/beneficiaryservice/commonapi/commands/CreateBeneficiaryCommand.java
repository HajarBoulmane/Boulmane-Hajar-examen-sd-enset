package net.hajar.beneficiaryservice.commonapi.commands;

import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.enums.PersonType;

@Getter
@NoArgsConstructor
public class CreateBeneficiaryCommand extends BaseCommand<String> {
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;

    public CreateBeneficiaryCommand(String id, String name, String firstName, String rib, PersonType personType) {
        super(id);
        this.name = name;
        this.firstName = firstName;
        this.rib = rib;
        this.personType = personType;
    }
}
