package kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class FeeCalculatorService {

    @KafkaListener(topics = "${app.topic.ownerinfotopic:ownerinfotopic}", groupId = "fee-calculator-service")
    public void handleOwnerSpeedRecord(OwnerSpeedRecord ownerSpeedRecord) {
        int fee = calculateFee(ownerSpeedRecord.getSpeed());

        System.out.printf(
                "FeeCalculatorService -> license plate: %s, owner: %s, speed: %.2f mph, fee: $%d%n",
                ownerSpeedRecord.getLicencePlate(),
                ownerSpeedRecord.getOwnerInfo(),
                ownerSpeedRecord.getSpeed(),
                fee);
    }

    private int calculateFee(double speed) {
        if (speed <= 77) {
            return 25;
        }
        if (speed <= 82) {
            return 45;
        }
        if (speed <= 90) {
            return 80;
        }
        return 125;
    }
}
