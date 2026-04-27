package kafka

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.producer.KafkaProducer
import org.apache.kafka.clients.producer.ProducerRecord
import org.apache.kafka.clients.producer.RecordMetadata
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import java.time.Duration

class KafkaHelper {

    // Producer

    @Keyword
    static RecordMetadata produceMessage(
        String broker,
        String topic,
        String key,
        Map payload
    ) {
        KafkaProducer<String, String> producer = buildProducer(broker)

        try {
            String message = JsonOutput.toJson(payload)
            ProducerRecord<String, String> record = new ProducerRecord<>(topic, key, message)
            RecordMetadata metadata = producer.send(record).get()
            producer.flush()

            KeywordUtil.logInfo("✅ Produced to [${topic}] | key=${key} | offset=${metadata.offset()}")
            return metadata

        } finally {
            producer.close()
        }
    }

    // Consumer

    @Keyword
    static List<Map> consumeMessages(
        String broker,
        String topic,
        String groupId,
        int timeoutMs = 5000,
        int maxMessages = 10
    ) {
        KafkaConsumer<String, String> consumer = buildConsumer(broker, groupId)
        consumer.subscribe([topic])

        List<Map> results = []

        try {
            int maxAttempts = 5
            for (int i = 0; i < maxAttempts; i++) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(timeoutMs))
                KeywordUtil.logInfo("Attempt ${i + 1} — Records: ${records.count()}")

                for (ConsumerRecord<String, String> record : records) {
                    def parsed = new JsonSlurper().parseText(record.value())
                    results << [
                        key      : record.key(),
                        value    : parsed,
                        offset   : record.offset(),
                        partition: record.partition(),
                        topic    : record.topic()
                    ]

                    if (results.size() >= maxMessages) break
                }

                if (results.size() > 0) break
            }

        } finally {
            consumer.close()
        }

        KeywordUtil.logInfo("✅ Consumed ${results.size()} message(s) from [${topic}]")
        return results
    }


    private static KafkaProducer<String, String> buildProducer(String broker) {
        Properties props = new Properties()
        props.put('bootstrap.servers', broker)
        props.put('key.serializer', 'org.apache.kafka.common.serialization.StringSerializer')
        props.put('value.serializer', 'org.apache.kafka.common.serialization.StringSerializer')
        props.put('acks', 'all')
        props.put('retries', '3')
        props.put('linger.ms', '1')
        return new KafkaProducer<>(props)
    }

    private static KafkaConsumer<String, String> buildConsumer(String broker, String groupId) {
        Properties props = new Properties()
        props.put('bootstrap.servers', broker)
        props.put('group.id', groupId)
        props.put('key.deserializer', 'org.apache.kafka.common.serialization.StringDeserializer')
        props.put('value.deserializer', 'org.apache.kafka.common.serialization.StringDeserializer')
        props.put('auto.offset.reset', 'earliest')
        props.put('enable.auto.commit', 'true')
        props.put('max.poll.records', '10')
        props.put('session.timeout.ms', '15000')
        return new KafkaConsumer<>(props)
    }
}