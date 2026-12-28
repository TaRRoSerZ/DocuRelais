package be.docurelais.document;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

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
}
