package be.docurelais.document;

import java.util.Optional;
import java.util.UUID;

public interface DocumentRepository {
    void save(Document document);
    Optional<Document> findById(UUID id);
}
