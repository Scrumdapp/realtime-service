package com.scrumdapp.realtimeservice.checkpoints.dto

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointUpdatedV1

data class CheckpointUpdatedEvent(
    val checkpointId: Long,
    val sessionId: Long,
    val groupId: Long,
    val userId: Long,
    val presence: Int?,
    val stars: Int?,
    val comment: String?,
    val impediment: String?
) {
    companion object {
        fun fromMessage(msg: CheckpointUpdatedV1): CheckpointUpdatedEvent {
            return CheckpointUpdatedEvent(
                msg.checkpointId,
                msg.sessionId,
                msg.groupId,
                msg.userId,
                msg.presence,
                msg.stars,
                msg.comment,
                msg.impediment
            )
        }
    }
}