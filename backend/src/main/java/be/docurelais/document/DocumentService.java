package be.docurelais.document;

import java.time.Instant;
import java.util.UUID;

public class DocumentService {
    private final DocumentStorage storage;
    private final DocumentRepository repository;

    public DocumentService(DocumentStorage storage, DocumentRepository repository) {
        this.storage = storage;
        this.repository = repository;
    }

    public Document upload(UUID recipientId, String fileName, byte[] content) {
        Document document = new Document(UUID.randomUUID(), recipientId, fileName, DocumentStatus.PENDING, Instant.now());
        storage.store(document.id(), content);
        repository.save(document);
        return document;
    }
}
