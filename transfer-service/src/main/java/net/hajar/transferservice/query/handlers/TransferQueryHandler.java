package net.hajar.transferservice.query.handlers;

import lombok.AllArgsConstructor;
import net.hajar.transferservice.query.entities.Transfer;
import net.hajar.transferservice.query.queries.GetAllTransfersQuery;
import net.hajar.transferservice.query.queries.GetTransferByIdQuery;
import net.hajar.transferservice.query.queries.GetTransfersByBeneficiaryQuery;
import net.hajar.transferservice.query.repository.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TransferQueryHandler {
    private TransferRepository transferRepository;

    @QueryHandler
    public List<Transfer> on(GetAllTransfersQuery query) {
        return transferRepository.findAll();
    }

    @QueryHandler
    public Transfer on(GetTransferByIdQuery query) {
        return transferRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found"));
    }

    @QueryHandler
    public List<Transfer> on(GetTransfersByBeneficiaryQuery query) {
        return transferRepository.findByBeneficiaryId(query.getBeneficiaryId());
    }
}
