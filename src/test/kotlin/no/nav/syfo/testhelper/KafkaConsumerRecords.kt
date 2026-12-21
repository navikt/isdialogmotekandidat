package no.nav.syfo.testhelper

import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.common.TopicPartition

fun <K, V> consumerRecords(
    records: Map<TopicPartition, List<ConsumerRecord<K, V>>>,
): ConsumerRecords<K, V> = ConsumerRecords(records, emptyMap())
