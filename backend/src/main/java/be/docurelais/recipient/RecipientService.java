package be.docurelais.recipient;

import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class RecipientService {
    private final RecipientRepository repository;

    public RecipientService(RecipientRepository repository) {
        this.repository = repository;
    }

    public Recipient create(String name, ChannelType channel, String destination) {
        Recipient createdRecipient = new Recipient(UUID.randomUUID(), name, destination, channel);
        repository.save(createdRecipient);
        return createdRecipient;
    }

    public Optional<Recipient> findById(UUID id) {
        return repository.findById(id);
    }
}
