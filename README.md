# Customer-Delivery Live Tracking Project

This project demonstrates real-time location tracking using Spring Boot, Kafka, and SSE (Server-Sent Events).

## Kafka Docker Setup
```bash
docker run -p 9092:9092 --name broker -e KAFKA_NODE_ID=1 -e KAFKA_PROCESS_ROLES=broker,controller -e KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093 -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 -e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER -e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT -e KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093 -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 -e KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR=1 -e KAFKA_TRANSACTION_STATE_LOG_MIN_ISR=1 -e KAFKA_GROUP_INITIAL_REBALANCE_DELAY_MS=0 -e KAFKA_NUM_PARTITIONS=3 apache/kafka:latest
```
## Create Kafka Topic
```bash
docker exec -it broker /bin/bash -c "/opt/kafka/bin/kafka-topics.sh --create --topic delivery-locations --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1 --if-not-exists"
```

## Run Spring Boot Services
```bash
mvn spring-boot:run  # Run both Customer Service and Delivery Service
```
## Test SSE Stream in Browser

http://localhost:8082/customer/track/ORD123

## Send Updates with curl

# Single Update
```bash
curl -X POST http://localhost:8081/delivery/location -H "Content-Type: application/json" -d '{"orderId":"ORD123","deliveryBoyId":"DB45","latitude":12.9716,"longitude":77.5946}'
```
# Simulate Live Movement
## Sending Location Updates via Curl

```bash
for i in {0..5}
do
  lat=$(awk "BEGIN {print (129716 + $i*10)/10000}")
  lon=$(awk "BEGIN {print (775946 + $i*10)/10000}")

  curl -X POST http://localhost:8081/delivery/location \
    -H "Content-Type: application/json" \
    -d "{\"orderId\":\"ORD123\",\"deliveryBoyId\":\"DB45\",\"latitude\":$lat,\"longitude\":$lon}"

  sleep 2
done
```

## End-to-End Flow

1. Delivery Service POSTs location → Kafka topic `delivery-locations`
2. Customer Service consumes from Kafka → SSE → Browser `/customer/track/{orderId}`
3. Browser receives live location updates
