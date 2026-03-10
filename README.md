# InterstateTrafficSensor

Spring Boot + Kafka project that simulates two interstate traffic cameras, calculates vehicle speed over a 0.5 mile distance, enriches speeding vehicles with owner data, and calculates the traffic fee.

## What It Does

- `Sensor` and `Sensor2` simulate cars passing camera 1 and camera 2.
- `SpeedService` listens to `cameratopic1` and `cameratopic2`, matches the same license plate across both cameras, and calculates speed in miles per hour.
- `OwnerService` handles only vehicles above `72 mph` and attaches made-up owner information.
- `FeeCalculatorService` calculates the speeding fee and prints the final result.

## Speed Formula

The cameras are `0.5` mile apart.

```text
speed = (0.5 / timeInSeconds) * 3600
```

Only cars above `72 mph` are treated as speeding.

## Fee Rules

- `72 - 77 mph` -> `$25`
- `77 - 82 mph` -> `$45`
- `82 - 90 mph` -> `$80`
- `> 90 mph` -> `$125`

## Topics

- `cameratopic1`
- `cameratopic2`
- `tofasttopic`
- `ownerinfotopic`

## Requirements

- Java `17`
- Maven `3.9+` or the included Maven wrapper
- A Kafka broker running on `localhost:9092`

## Run

Start Kafka first, then run:

```bash
mvn spring-boot:run
```

Or on Windows with the wrapper:

```bash
.\mvnw.cmd spring-boot:run
```

## Console Output

The application prints three stages to the console:

- Every detected vehicle speed
- Owner information for speeding vehicles
- Final fee details: license plate, owner info, speed, and fee

## Main Files

- `src/main/java/kafka/Sensor.java`
- `src/main/java/kafka/Sensor2.java`
- `src/main/java/kafka/SpeedService.java`
- `src/main/java/kafka/OwnerService.java`
- `src/main/java/kafka/FeeCalculatorService.java`
