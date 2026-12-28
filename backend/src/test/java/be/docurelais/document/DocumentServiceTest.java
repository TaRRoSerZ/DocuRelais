package be.docurelais.document;

import be.docurelais.recipient.ChannelType;
import be.docurelais.recipient.Recipient;
import be.docurelais.recipient.RecipientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DocumentServiceTest {

    @Mock
    DocumentStorage storage;
    @Mock
    DocumentRepository documents;
    @Mock
    RecipientRepository recipients;
    @InjectMocks
    DocumentService service;


    @Test
    void shouldRejectDocumentToUnknownRecipientId() {
        assertThrows(RecipientNotFoundException.class,
                () -> service.upload(UUID.randomUUID(), "myFile.pdf", "hello".getBytes())
                );
        verify(documents, never()).save(any());
        verifyNoInteractions(storage);
    }

    @Test
    void shouldStoreAndSaveUploadedDocument() {
        UUID recipientId = UUID.randomUUID();
        Recipient recipient = new Recipient(recipientId, "Lena", "lena@gmail.com", ChannelType.EMAIL);
        byte[] content = "hello".getBytes();
        when(recipients.findById(recipientId)).thenReturn(Optional.of(recipient));

        Document document = service.upload(recipientId, "invoice.pdf", content);

        assertEquals(DocumentStatus.PENDING, document.status());
        verify(storage).store(document.id(), content);
        verify(documents).save(document);
    }
}
