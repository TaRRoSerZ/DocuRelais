package be.docurelais.document;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DocumentController.class)
public class DocumentControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    DocumentService service;

    @Test
    void shouldCreateDocumentAndReturn201Status() throws Exception {
        UUID recipientId = UUID.randomUUID();
        Document document = new Document(UUID.randomUUID(), recipientId, "invoice.pdf", DocumentStatus.PENDING, Instant.now());
        MockMultipartFile file = new MockMultipartFile(
                "file", "invoice.pdf", "application/pdf", "hello".getBytes());
        when(service.upload(any(), any(), any()))
                .thenReturn(document);
        mockMvc.perform(multipart("/documents")
                        .file(file)
                        .param("recipientId", recipientId.toString())
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(DocumentStatus.PENDING.toString()));;
    }

    @Test
    void shouldReturn400WhenRecipientIdDoesNotExist() throws Exception {
        UUID recipientId = UUID.randomUUID();
        MockMultipartFile file = new MockMultipartFile(
                "file", "invoice.pdf", "application/pdf", "hello".getBytes());
        when(service.upload(any(), any(), any()))
                .thenThrow(new RecipientNotFoundException("Recipient not found"));

        mockMvc.perform(multipart("/documents")
                .file(file)
                .param("recipientId", recipientId.toString())
        )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Recipient not found"));

    }

}
