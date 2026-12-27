package be.docurelais.recipient;

public record CreateRecipientRequest(
        String name,
        ChannelType channel,
        String destination
) {
}
