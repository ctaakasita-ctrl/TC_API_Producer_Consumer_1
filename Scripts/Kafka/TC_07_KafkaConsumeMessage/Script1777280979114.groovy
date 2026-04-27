import internal.GlobalVariable as GV
import kafka.KafkaHelper
import common.AssertionHelper

def messages = KafkaHelper.consumeMessages(
    GV.KAFKA_BROKER,
    GV.KAFKA_TOPIC,
    GV.KAFKA_GROUP_ID,
    GV.KAFKA_TIMEOUT_MS.toInteger()
)

AssertionHelper.verifyListNotEmpty(messages, 'kafka messages')

def first = messages[0]
AssertionHelper.verifyNotNull(first.value.userId, 'message.userId')
AssertionHelper.verifyNotNull(first.value.email, 'message.email')
AssertionHelper.verifyNotNull(first.value.action, 'message.action')
AssertionHelper.verifyEquals(first.topic, GV.KAFKA_TOPIC, 'topic')