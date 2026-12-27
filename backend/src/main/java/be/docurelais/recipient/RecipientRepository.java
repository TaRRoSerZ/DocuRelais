package be.docurelais.recipient;

import java.util.Optional;
import java.util.UUID;

public interface RecipientRepository {
    void save(Recipient recipient);
    Optional<Recipient> findById(UUID id);
}
