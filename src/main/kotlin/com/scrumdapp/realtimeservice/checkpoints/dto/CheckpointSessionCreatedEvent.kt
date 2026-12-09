package com.scrumdapp.realtimeservice.checkpoints.dto

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointSessionCreatedV1
import java.time.LocalTime

class CheckpointSessionCreatedEvent(
    val id: Long,
    val groupId: Long,
    val ownerId: Long,
    val startTime: LocalTime,
    val duration: Int,
    val name: String
) {
    companion object {
        fun fromMessage(msg: CheckpointSessionCreatedV1): CheckpointSessionCreatedEvent {
            return CheckpointSessionCreatedEvent(
                msg.sessionId,
                msg.groupId,
                msg.ownerId,
                msg.startTime,
                msg.durationMinutes,
                msg.name
            )
        }
    }
}