package be.docurelais.recipient;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryRecipientRepositoryTest {
    @Test
    void shouldFindRecipientById() {
        InMemoryRecipientRepository recipients = new InMemoryRecipientRepository();
        Recipient lena = new Recipient(UUID.randomUUID(), "Lena", "lena@gmail.com", ChannelType.EMAIL);
        recipients.save(lena);
        Optional<Recipient> searchByIdResult = recipients.findById(lena.id());
        assertEquals(Optional.of(lena), searchByIdResult);
    }
    @Test
    void shouldFindEmptyBoxForUnknownRecipientId() {
        InMemoryRecipientRepository recipients = new InMemoryRecipientRepository();
        Optional<Recipient> searchByIdResult = recipients.findById(UUID.randomUUID());
        assertTrue(searchByIdResult.isEmpty());
    }

}