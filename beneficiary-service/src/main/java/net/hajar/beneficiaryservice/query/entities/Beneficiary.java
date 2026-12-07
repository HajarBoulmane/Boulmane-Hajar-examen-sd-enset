package net.hajar.beneficiaryservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.*;
import net.hajar.beneficiaryservice.commonapi.enums.PersonType;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {
    @Id
    private String id;
    private String name;
    private String firstName;
    private String rib;
    @Enumerated(EnumType.STRING)
    private PersonType personType;
}
