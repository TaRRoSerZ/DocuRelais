package be.docurelais.recipient;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "recipients")
public class RecipientEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String destination;

    @Enumerated(EnumType.STRING)
    private ChannelType channel;

    protected RecipientEntity() {}

    public RecipientEntity(UUID id, String name, ChannelType channel, String destination) {
        this.id = id;
        this.name = name;
        this.destination = destination;
        this.channel = channel;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDestination() {
        return destination;
    }

    public ChannelType getChannel() {
        return channel;
    }
}
