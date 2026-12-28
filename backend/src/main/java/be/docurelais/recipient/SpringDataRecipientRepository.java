package be.docurelais.recipient;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataRecipientRepository extends JpaRepository<RecipientEntity, UUID> {
}
