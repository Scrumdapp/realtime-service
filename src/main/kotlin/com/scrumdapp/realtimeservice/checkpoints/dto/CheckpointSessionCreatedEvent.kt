package com.scrumdapp.realtimeservice.checkpoints.dto

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointSessionCreatedV1
import java.time.LocalDate
import java.time.LocalTime

class CheckpointSessionCreatedEvent(
    val sessionId: Long,
    val groupId: Long,
    val ownerId: Long,
    val createdDate: LocalDate,
    val startTime: LocalTime,
    val durationMinutes: Int,
    val name: String
) {
    companion object {
        fun fromMessage(msg: CheckpointSessionCreatedV1): CheckpointSessionCreatedEvent {
            return CheckpointSessionCreatedEvent(
                msg.sessionId,
                msg.groupId,
                msg.ownerId,
                msg.createdDate,
                msg.startTime,
                msg.durationMinutes,
                msg.name
            )
        }
    }
}