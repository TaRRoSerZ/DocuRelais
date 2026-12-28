package be.docurelais.document;

import java.util.UUID;

public interface DocumentStorage {
    void store(UUID documentId, byte[] content);
    byte[] load(UUID documentId);
}
