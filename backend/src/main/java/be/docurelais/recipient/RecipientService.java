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

        if (channel == ChannelType.EMAIL && !isValidEmail(destination)) {
            throw new InvalidDestinationException("Invalid email address: " + destination);
        }

        if ( channel == ChannelType.PEPPOL && !isValidPeppolId(destination)) {
            throw new InvalidDestinationException("Invalid peppol id: " + destination);
        }

        Recipient createdRecipient = new Recipient(UUID.randomUUID(), name, destination, channel);
        repository.save(createdRecipient);
        return createdRecipient;
    }

    public Optional<Recipient> findById(UUID id) {
        return repository.findById(id);
    }

    private boolean isValidEmail(String value) {
        return value.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    }

    private boolean isValidPeppolId(String value) {
        return value.matches("\\d{4}:\\d{10}");
    }
}
