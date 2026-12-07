package net.hajar.beneficiaryservice.commonapi.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.enums.PersonType;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBeneficiaryRequestDTO {
    private String name;
    private String firstName;
    private String rib;
    private PersonType personType;
}
