package be.docurelais.recipient;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RecipientController.class)
public class RecipientControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    RecipientService service;

    @Test
    void shouldReturn400WhenNameIsMissing() throws Exception {
        mockMvc.perform(post("/recipients")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "channel":"PEPPOL",
                            "destination":"0208:0123456789"
                        }
                        """))
        .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn404WhenRecipientIsUnknown() throws Exception {
        UUID id = UUID.randomUUID();
        when(service.findById(id)).thenReturn(Optional.empty());

        mockMvc.perform(get("/recipients/{id}", id))
                .andExpect(status().isNotFound());

    }

    @Test
    void shouldReturn400WhenDestinationIsInvalid() throws Exception {
        when(service.create("Lena", ChannelType.EMAIL, "not-an-email"))
                .thenThrow(new InvalidDestinationException("Invalid email address"));

        mockMvc.perform(post("/recipients")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "name":"Lena",
                        "channel":"EMAIL",
                        "destination":"not-an-email"
                        }
                        """))
                .andExpect(status().isBadRequest());
    }
}
