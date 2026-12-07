package net.hajar.beneficiaryservice.query.tools;

import lombok.AllArgsConstructor;
import net.hajar.beneficiaryservice.query.entities.Beneficiary;
import net.hajar.beneficiaryservice.query.repository.BeneficiaryRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BeneficiaryMcpTools {
    private BeneficiaryRepository beneficiaryRepository;

    @Tool(description = "Retourne la liste de tous les bénéficiaires")
    public List<Beneficiary> getAllBeneficiaries() {
        return beneficiaryRepository.findAll();
    }

    @Tool(description = "Retourne un bénéficiaire à partir de son identifiant")
    public Beneficiary getBeneficiaryById(
            @ToolParam(description = "Identifiant du bénéficiaire") String id) {
        return beneficiaryRepository.findById(id).orElse(null);
    }
}