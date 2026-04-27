import internal.GlobalVariable as GV
import kafka.KafkaHelper
import common.AssertionHelper

import internal.GlobalVariable as GV
import kafka.KafkaHelper
import rest.RestHelper
import common.AssertionHelper

def data    = RestHelper.loadTestData()
def payload = data.kafka_event as Map
payload['timestamp'] = new Date().toInstant().toString()

def metadata = KafkaHelper.produceMessage(
    GV.KAFKA_BROKER,
    GV.KAFKA_TOPIC,
    "user-${payload.userId}",
    payload
)

AssertionHelper.verifyNotNull(metadata, 'metadata')
AssertionHelper.verifyEquals(metadata.topic(), GV.KAFKA_TOPIC, 'topic')