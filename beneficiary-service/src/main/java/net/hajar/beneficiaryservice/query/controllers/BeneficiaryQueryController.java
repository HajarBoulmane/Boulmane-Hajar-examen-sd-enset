package net.hajar.beneficiaryservice.query.controllers;

import lombok.AllArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.queries.GetAllBeneficiariesQuery;
import net.hajar.beneficiaryservice.commonapi.queries.GetBeneficiaryByIdQuery;
import net.hajar.beneficiaryservice.query.entities.Beneficiary;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/beneficiaries")
@AllArgsConstructor
public class BeneficiaryQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> getAll() {
        return queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Beneficiary> getById(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handle(Exception e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
