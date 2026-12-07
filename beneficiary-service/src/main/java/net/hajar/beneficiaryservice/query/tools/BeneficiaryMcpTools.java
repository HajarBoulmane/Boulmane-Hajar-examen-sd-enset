package net.hajar.beneficiaryservice.query.tools;

import lombok.AllArgsConstructor;
import net.hajar.beneficiaryservice.query.entities.Beneficiary;
import net.hajar.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import net.hajar.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BeneficiaryMcpTools {
    private QueryGateway queryGateway;

    @Tool(description = "Retourne la liste de tous les bénéficiaires")
    public List<Beneficiary> getAllBeneficiaries() {
        return queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)).join();
    }

    @Tool(description = "Retourne un bénéficiaire à partir de son identifiant")
    public Beneficiary getBeneficiaryById(
            @ToolParam(description = "Identifiant du bénéficiaire") String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)).join();
    }
}
