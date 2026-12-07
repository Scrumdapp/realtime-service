package com.scrumdapp.realtimeservice.checkpoints

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointSessionCreatedV1
import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointUpdatedV1
import com.scrumdapp.realtimeservice.checkpoints.dto.CheckpointSessionCreatedEvent
import com.scrumdapp.realtimeservice.checkpoints.dto.CheckpointUpdatedEvent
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
        template.convertAndSend("/groups/${data.groupId}/sessions.created", CheckpointSessionCreatedEvent.fromMessage(data))
    }

    @KafkaListener
    fun checkpointUpdated(data: CheckpointUpdatedV1) {
        template.convertAndSend("/sessions/${data.sessionId}/checkpoint.updated", CheckpointUpdatedEvent.fromMessage(data))
    }

}