package net.hajar.transferservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.hajar.transferservice.enums.TransferStatus;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferStatusUpdatedEvent {
    private String id;
    private TransferStatus oldStatus;
    private TransferStatus newStatus;
}
