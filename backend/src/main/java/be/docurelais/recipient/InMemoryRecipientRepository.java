package be.docurelais.recipient;

import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryRecipientRepository implements RecipientRepository {
    private final Map<UUID, Recipient> recipients = new ConcurrentHashMap<>();

    @Override
    public void save(Recipient recipient) {
        recipients.put(recipient.id(), recipient);
    }

    @Override
    public Optional<Recipient> findById(UUID id) {
        return Optional.ofNullable(recipients.get(id));
    }
}
