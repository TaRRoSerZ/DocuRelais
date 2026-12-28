package be.docurelais.document;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class LocalDocumentStorageTest {
    @TempDir
    Path folder;

    @Test
    void shouldLoadStoredContent() {
        LocalDocumentStorage storage = new LocalDocumentStorage(folder);
        UUID id = UUID.randomUUID();
        byte[] content = "hello".getBytes();

        storage.store(id, content);
        byte[] storedContent = storage.load(id);

        assertArrayEquals(content, storedContent);

    }

    @Test
    void shouldStoreAndSaveUploadedDocument() {
        DocumentStorage storage = mock(DocumentStorage.class);
        DocumentRepository repository = mock(DocumentRepository.class);
        DocumentService service = new DocumentService(storage, repository);
        byte[] content = "hello".getBytes();

        Document document = service.upload(UUID.randomUUID(), "invoice.pdf", content);

        assertEquals(DocumentStatus.PENDING, document.status());
        verify(storage).store(document.id(), content);
        verify(repository).save(document);
    }
}
