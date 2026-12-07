package net.hajar.transferservice.command.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.hajar.transferservice.enums.TransferStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTransferStatusRequestDTO {
    private TransferStatus newStatus;
}
