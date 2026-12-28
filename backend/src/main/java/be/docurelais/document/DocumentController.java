package be.docurelais.document;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/documents")
public class DocumentController {
    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Document upload(@RequestParam UUID recipientId, @RequestParam MultipartFile file) throws IOException {
        return service.upload(recipientId, file.getOriginalFilename(), file.getBytes());
    }
}
