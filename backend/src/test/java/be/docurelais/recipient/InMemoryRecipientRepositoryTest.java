package be.docurelais.recipient;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryRecipientRepositoryTest {
    @Test
    void shouldFindRecipientById() {
        InMemoryRecipientRepository repository = new InMemoryRecipientRepository();
        Recipient lena = new Recipient(UUID.randomUUID(), "Lena", "lena@gmail.com", ChannelType.EMAIL);
        repository.save(lena);
        Optional<Recipient> searchByIdResult = repository.findById(lena.id());
        assertEquals(Optional.of(lena), searchByIdResult);
    }
    @Test
    void shouldReturnEmptyWhenIdIsUnknown() {
        InMemoryRecipientRepository repository = new InMemoryRecipientRepository();
        Optional<Recipient> searchByIdResult = repository.findById(UUID.randomUUID());
        assertTrue(searchByIdResult.isEmpty());
    }

}