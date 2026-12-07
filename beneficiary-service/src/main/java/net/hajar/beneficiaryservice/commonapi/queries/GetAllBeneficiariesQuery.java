package net.hajar.beneficiaryservice.commonapi.queries;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// l'annotation Jackson évite l'erreur "empty bean" à la sérialisation
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAllBeneficiariesQuery {
}
