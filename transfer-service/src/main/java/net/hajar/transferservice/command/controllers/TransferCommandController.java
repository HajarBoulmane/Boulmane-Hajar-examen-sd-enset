package net.hajar.transferservice.command.controllers;

import lombok.AllArgsConstructor;
import net.hajar.transferservice.command.commands.CreateTransferCommand;
import net.hajar.transferservice.command.commands.UpdateTransferStatusCommand;
import net.hajar.transferservice.command.dtos.CreateTransferRequestDTO;
import net.hajar.transferservice.command.dtos.UpdateTransferStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/transfers")
@AllArgsConstructor
public class TransferCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CreateTransferRequestDTO r) {
        return commandGateway.send(new CreateTransferCommand(
                UUID.randomUUID().toString(),
                r.getBeneficiaryId(),
                r.getSourceRib(),
                r.getAmount(),
                r.getDescription(),
                new Date(),
                r.getType()
        ));
    }

    @PutMapping("/updateStatus/{id}")
    public CompletableFuture<String> updateStatus(@PathVariable String id,
                                                  @RequestBody UpdateTransferStatusRequestDTO r) {
        return commandGateway.send(new UpdateTransferStatusCommand(id, r.getNewStatus()));
    }

    @GetMapping("/eventStore/{id}")
    public Stream<Object> eventStore(@PathVariable String id) {
        return eventStore.readEvents(id).asStream().map(m -> m.getPayload());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handle(Exception e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
