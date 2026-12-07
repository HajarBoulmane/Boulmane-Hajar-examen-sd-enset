package net.hajar.beneficiaryservice.command.controllers;

import lombok.AllArgsConstructor;
import net.hajar.beneficiaryservice.commonapi.commands.CreateBeneficiaryCommand;
import net.hajar.beneficiaryservice.commonapi.dtos.CreateBeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/beneficiaries")
@AllArgsConstructor
public class BeneficiaryCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CreateBeneficiaryRequestDTO r) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(),
                r.getName(),
                r.getFirstName(),
                r.getRib(),
                r.getPersonType()
        ));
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
