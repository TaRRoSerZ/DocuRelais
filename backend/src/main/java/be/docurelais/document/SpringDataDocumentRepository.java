package be.docurelais.document;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataDocumentRepository extends JpaRepository<DocumentEntity, UUID> {
}
