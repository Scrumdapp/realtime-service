package com.scrumdapp.realtimeservice.checkpoints

import com.scrumdapp.realtimeservice.checkpoints.dto.CheckpointSessionCreatedEvent
import com.scrumdapp.realtimeservice.checkpoints.dto.CheckpointUpdatedEvent
import com.scrumdapp.realtimeservice.checkpoints.events.CheckpointSessionCreatedV1
import com.scrumdapp.realtimeservice.checkpoints.events.UserCheckpointUpdatedV1
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.stereotype.Controller
import tools.jackson.databind.ObjectMapper

@Controller
class GroupKafkaListener(
    val template: SimpMessagingTemplate
) {
    val parser = ObjectMapper()

    @KafkaListener
    fun sessionCreated(data: CheckpointSessionCreatedV1) {
        template.convertAndSend("/groups/${data.groupId}/sessions.created", CheckpointSessionCreatedEvent(data.sessionId))
    }

    @KafkaListener
    fun checkpointUpdated(data: CheckpointUpda) {
        template.convertAndSend("/sessions/${data.sessionId}/checkpoint.updated", CheckpointUpdatedEvent(data.userId))
    }

}