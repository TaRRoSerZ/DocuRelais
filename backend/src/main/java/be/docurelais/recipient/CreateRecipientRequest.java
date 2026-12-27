package be.docurelais.recipient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateRecipientRequest(
        @NotBlank String name,
        @NotNull ChannelType channel,
        @NotBlank String destination
) {
}
