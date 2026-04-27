# Katalon API & Kafka Test Project

## Tech Stack
- **Katalon Studio** 9.x+
- **ReqRes.in** — Public REST API
- **Apache Kafka** via Docker
- **kafka-clients** 3.5.0

## Prerequisites
- Docker & Docker Compose installed
- Katalon Studio installed
- Java 11+

## Create topic
kafka-topics --create \
  --bootstrap-server localhost:9092 \
  --topic user-events \
  --partitions 1 \
  --replication-factor 1

## Verify topic
kafka-topics --list --bootstrap-server localhost:9092

## How to Run

### 1. Start Kafka
```bash
docker-compose up -d
```

### 2. Verify Kafka Running
```bash
docker ps
docker logs kafka | tail -20
```

### 3. Open Project di Katalon Studio
- File → Open Project → pilih folder ini

### 4. Add Library
- Project → Settings → Library Management
- Add `Libs/kafka-clients-3.5.0.jar`

### 5. Run Test Suite
- Buka `Test Suites/TS_FullRegression`
- Klik **Run**

## Test Coverage

| No | Test Case | Tipe | Endpoint/Topic |
|----|-----------|------|----------------|
| 1 | TC_01_GetListUsers | REST Consumer | GET /api/users |
| 2 | TC_02_GetSingleUser | REST Consumer | GET /api/users/2 |
| 3 | TC_03_CreateUser | REST Producer | POST /api/users |
| 4 | TC_04_UpdateUser | REST Producer | PUT /api/users/2 |
| 5 | TC_05_DeleteUser | REST Producer | DELETE /api/users/2 |
| 6 | TC_06_KafkaProduceMessage | Kafka Setup | topic: user-events |
| 7 | TC_07_KafkaConsumeMessage | Kafka Consumer | topic: user-events |

## Stop Kafka
```bash
docker-compose down
```