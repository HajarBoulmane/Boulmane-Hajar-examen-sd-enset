package net.hajar.transferservice.command.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.hajar.transferservice.enums.TransferType;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTransferRequestDTO {
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private TransferType type;
}
