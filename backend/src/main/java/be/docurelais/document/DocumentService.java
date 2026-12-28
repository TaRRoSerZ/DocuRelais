package be.docurelais.document;

import be.docurelais.recipient.RecipientRepository;

import java.time.Instant;
import java.util.UUID;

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
            throw new RecipientNotFoundException("Cet utilisateur n'existe pas");
        }

        Document document = new Document(UUID.randomUUID(), recipientId, fileName, DocumentStatus.PENDING, Instant.now());
        storage.store(document.id(), content);
        repository.save(document);
        return document;
    }
}
