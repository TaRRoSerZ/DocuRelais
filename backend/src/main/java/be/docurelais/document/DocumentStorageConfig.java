package be.docurelais.document;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;

@Configuration
public class DocumentStorageConfig {

    @Bean
    DocumentStorage documentStorage(@Value("${docurelais.storage.folder}") String folder) {
        return new LocalDocumentStorage(Path.of(folder));
    }
}
