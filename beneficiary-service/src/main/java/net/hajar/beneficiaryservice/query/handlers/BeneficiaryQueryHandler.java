package net.hajar.beneficiaryservice.query.handlers;

import lombok.AllArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.queries.GetAllBeneficiariesQuery;
import net.hajar.beneficiaryservice.commonapi.queries.GetBeneficiaryByIdQuery;
import net.hajar.beneficiaryservice.query.entities.Beneficiary;
import net.hajar.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BeneficiaryQueryHandler {
    private BeneficiaryRepository beneficiaryRepository;

    @QueryHandler
    public List<Beneficiary> on(GetAllBeneficiariesQuery query) {
        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryByIdQuery query) {
        return beneficiaryRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));
    }
}
