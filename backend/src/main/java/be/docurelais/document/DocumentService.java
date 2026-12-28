package be.docurelais.document;

import be.docurelais.recipient.RecipientRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class DocumentService {
    private final DocumentStorage storage;
    private final DocumentRepository repository;
    private final RecipientRepository recipients;

    public DocumentService(DocumentStorage storage, DocumentRepository repository, RecipientRepository recipients) {
        this.storage = storage;
        this.repository = repository;
        this.recipients = recipients;
    }

    public Document upload(UUID recipientId, String fileName, byte[] content) {
        if (recipients.findById(recipientId).isEmpty()) {
            throw new RecipientNotFoundException("Recipient not found: " + recipientId);
        }

        Document document = new Document(UUID.randomUUID(), recipientId, fileName, DocumentStatus.PENDING, Instant.now());
        storage.store(document.id(), content);
        repository.save(document);
        return document;
    }
}
