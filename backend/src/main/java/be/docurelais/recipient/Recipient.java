package be.docurelais.recipient;

import java.util.UUID;

public record Recipient(
        UUID id,
        String name,
        String destination,
        ChannelType channel
        ) { }
