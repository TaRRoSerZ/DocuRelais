package be.docurelais.document;

import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaDocumentRepository implements DocumentRepository{
    private final SpringDataDocumentRepository springData;

    public JpaDocumentRepository(SpringDataDocumentRepository springData) {
        this.springData = springData;
    }

    @Override
    public void save(Document document) {
        DocumentEntity documentEntity = new DocumentEntity(document.id(),document.recipientId(), document.fileName(), document.status(), document.createdAt());
        springData.save(documentEntity);
    }

    @Override
    public Optional<Document> findById(UUID id) {
        return springData.findById(id).map(documentEntity -> new Document(documentEntity.getId(), documentEntity.getRecipientId(), documentEntity.getFileName(), documentEntity.getStatus(), documentEntity.getCreatedAt()));
    }
}
