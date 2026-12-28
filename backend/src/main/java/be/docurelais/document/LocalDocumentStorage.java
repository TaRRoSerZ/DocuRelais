package be.docurelais.document;

import javax.swing.*;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class LocalDocumentStorage implements DocumentStorage{
    private final Path folder;

    public LocalDocumentStorage(Path folder) {
        this.folder = folder;
    }

    @Override
    public void store(UUID documentId, byte[] content) {
        try {
            Files.createDirectories(folder);
            Files.write(pathOf(documentId), content);

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public byte[] load(UUID documentId) {
        try {
            return Files.readAllBytes(pathOf(documentId));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Path pathOf(UUID documentId) {
        return folder.resolve(documentId + ".pdf");
    }
}
