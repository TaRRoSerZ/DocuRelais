package be.docurelais.recipient;

import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaRecipientRepository implements RecipientRepository{
    private final SpringDataRecipientRepository springData;

    public JpaRecipientRepository(SpringDataRecipientRepository springData) {
        this.springData = springData;
    }

    @Override
    public void save(Recipient recipient) {
        RecipientEntity recipientEntity = new RecipientEntity(recipient.id(),  recipient.name(), recipient.channel(), recipient.destination());
        springData.save(recipientEntity);
    }

    @Override
    public Optional<Recipient> findById(UUID id) {
        return springData.findById(id).map(recipientEntity -> new Recipient(recipientEntity.getId(), recipientEntity.getName(), recipientEntity.getDestination(), recipientEntity.getChannel()));
    }
}
