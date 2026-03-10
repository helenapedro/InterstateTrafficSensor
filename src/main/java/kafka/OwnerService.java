package kafka;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OwnerService {
    private final Map<String, OwnerInfo> ownerDirectory = new ConcurrentHashMap<>();

    @Autowired
    private Sender sender;

    @Value("${app.topic.ownerinfotopic:ownerinfotopic}")
    private String ownerInfoTopic;

    @KafkaListener(topics = "${app.topic.tofasttopic:tofasttopic}", groupId = "owner-service")
    public void handleSpeedingRecord(SpeedingRecord speedingRecord) {
        OwnerInfo ownerInfo = ownerDirectory.computeIfAbsent(
                speedingRecord.getLicencePlate(),
                this::createOwnerInfo);

        System.out.printf("OwnerService -> license plate: %s, owner: %s%n",
                speedingRecord.getLicencePlate(), ownerInfo);

        sender.send(ownerInfoTopic,
                new OwnerSpeedRecord(speedingRecord.getLicencePlate(), speedingRecord.getSpeed(), ownerInfo));
    }

    private OwnerInfo createOwnerInfo(String licencePlate) {
        String suffix = licencePlate.length() > 3
                ? licencePlate.substring(Math.max(0, licencePlate.length() - 3))
                : licencePlate;

        return new OwnerInfo(
                "Owner " + suffix,
                suffix + " Interstate Ave, Springfield",
                "555-01" + suffix);
    }
}
