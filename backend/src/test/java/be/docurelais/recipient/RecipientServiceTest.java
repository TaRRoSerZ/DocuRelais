package be.docurelais.recipient;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipientServiceTest {
    @Mock
    RecipientRepository repository;
    @InjectMocks
    RecipientService service;

    @Test
    void shouldFindRecipientById() {
        Recipient lena = new Recipient(UUID.randomUUID(), "Lena", "lena@gmail.com", ChannelType.EMAIL);
        when(repository.findById(lena.id())).thenReturn(Optional.of(lena));

        assertEquals(Optional.of(lena), service.findById(lena.id()));
    }

    @Test
    void shouldCreateRecipientWithEmail() {
        Recipient created = service.create("Lena", ChannelType.EMAIL, "lena@gmail.com");
        assertEquals("Lena", created.name());
        assertEquals(ChannelType.EMAIL, created.channel());
        assertEquals("lena@gmail.com", created.destination());
        assertNotNull(created.id());

        verify(repository).save(created);
    }

    @Test
    void shouldCreateRecipientWithPeppolId() {
        Recipient created = service.create("Lena", ChannelType.PEPPOL, "0208:0123456789");
        assertEquals("Lena", created.name());
        assertEquals(ChannelType.PEPPOL, created.channel());
        assertEquals("0208:0123456789", created.destination());

        verify(repository).save(created);
    }

    @Test
    void shouldAcceptEmailContainingLetterS() {
        Recipient created = service.create("Sophie", ChannelType.EMAIL, "sophie@gmail.com");
        assertEquals("Sophie", created.name());
        assertEquals(ChannelType.EMAIL, created.channel());
        assertEquals("sophie@gmail.com", created.destination());
        assertNotNull(created.id());

        verify(repository).save(created);
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(InvalidDestinationException.class,
                () -> service.create("Lena", ChannelType.EMAIL, "blabla@@fr.be"));
        verify(repository, never()).save(any());
    }

    @Test
    void shouldRejectInvalidPeppolId() {
        assertThrows(InvalidDestinationException.class,
                () -> service.create("Lena", ChannelType.PEPPOL, "abcd"));
        verify(repository, never()).save(any());
    }

}