package kafka;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SpeedService {
    private static final double DISTANCE_IN_MILES = 0.5;
    private static final double SPEED_LIMIT_WITH_TOLERANCE = 72.0;

    private final Map<String, SensorRecord> firstCameraRecords = new ConcurrentHashMap<>();

    @Autowired
    private Sender sender;

    @Value("${app.topic.tofasttopic:tofasttopic}")
    private String tooFastTopic;

    @KafkaListener(topics = {"cameratopic1", "cameratopic2"}, groupId = "speed-service")
    public void handleSensorRecord(SensorRecord sensorRecord) {
        if (sensorRecord.getCameraId() == 1) {
            firstCameraRecords.put(sensorRecord.getLicencePlate(), sensorRecord);
            return;
        }

        if (sensorRecord.getCameraId() != 2) {
            return;
        }

        SensorRecord firstRecord = firstCameraRecords.remove(sensorRecord.getLicencePlate());
        if (firstRecord == null) {
            return;
        }

        int travelTimeInSeconds = calculateTravelTimeInSeconds(firstRecord, sensorRecord);
        if (travelTimeInSeconds <= 0) {
            return;
        }

        double speed = (DISTANCE_IN_MILES / travelTimeInSeconds) * 3600;
        System.out.printf("SpeedService -> license plate: %s, speed: %.2f mph%n",
                sensorRecord.getLicencePlate(), speed);

        if (speed > SPEED_LIMIT_WITH_TOLERANCE) {
            sender.send(tooFastTopic, new SpeedingRecord(sensorRecord.getLicencePlate(), speed));
        }
    }

    private int calculateTravelTimeInSeconds(SensorRecord firstRecord, SensorRecord secondRecord) {
        int firstSecondOfHour = (firstRecord.getMinute() * 60) + firstRecord.getSecond();
        int secondSecondOfHour = (secondRecord.getMinute() * 60) + secondRecord.getSecond();
        int difference = secondSecondOfHour - firstSecondOfHour;

        if (difference < 0) {
            difference += 3600;
        }

        return difference;
    }
}
