package net.hajar.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.transferservice.enums.TransferStatus;
import net.hajar.transferservice.enums.TransferType;

import java.util.Date;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferCreatedEvent {
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private Date date;
    private TransferType type;
    private TransferStatus status;
}
