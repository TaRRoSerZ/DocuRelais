package be.docurelais.recipient;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/recipients")
public class RecipientController {
    private final RecipientService service;

    public RecipientController(RecipientService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Recipient create(@Valid @RequestBody CreateRecipientRequest request) {
        return service.create(request.name(), request.channel(), request.destination());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipient> findById(@PathVariable UUID id) {
        Optional<Recipient> recipient = service.findById(id);
        return recipient.isPresent() ? ResponseEntity.ok(recipient.get()) : ResponseEntity.notFound().build();
    }

}
