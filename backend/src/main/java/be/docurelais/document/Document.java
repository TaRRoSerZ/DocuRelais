package be.docurelais.document;

import java.time.Instant;
import java.util.UUID;

public record Document(
        UUID id,
        UUID recipientId,
        String fileName,
        DocumentStatus status,
        Instant createdAt
) { }
