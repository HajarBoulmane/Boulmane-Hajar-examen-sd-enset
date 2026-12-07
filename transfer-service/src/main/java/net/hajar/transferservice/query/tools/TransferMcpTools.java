package net.hajar.transferservice.query.tools;

import lombok.AllArgsConstructor;
import net.hajar.transferservice.query.entities.Transfer;
import net.hajar.transferservice.query.queries.GetAllTransfersQuery;
import net.hajar.transferservice.query.queries.GetTransferByIdQuery;
import net.hajar.transferservice.query.queries.GetTransfersByBeneficiaryQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TransferMcpTools {
    private QueryGateway queryGateway;

    @Tool(description = "Retourne la liste de tous les virements")
    public List<Transfer> getAllTransfers() {
        return queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class)).join();
    }

    @Tool(description = "Retourne un virement à partir de son identifiant")
    public Transfer getTransferById(
            @ToolParam(description = "Identifiant du virement") String id) {
        return queryGateway.query(new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class)).join();
    }

    @Tool(description = "Retourne les virements d'un bénéficiaire à partir de son identifiant")
    public List<Transfer> getTransfersByBeneficiary(
            @ToolParam(description = "Identifiant du bénéficiaire") String beneficiaryId) {
        return queryGateway.query(new GetTransfersByBeneficiaryQuery(beneficiaryId),
                ResponseTypes.multipleInstancesOf(Transfer.class)).join();
    }
}
