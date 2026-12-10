package com.scrumdapp.realtimeservice.checkpoints.dto

import com.scrumdapp.pkgs.kafka.messages.checkpoints.CheckpointUpdatedV1

data class CheckpointUpdatedEvent(
    val id: Long,
    val groupUser: Long,
    val sessionId: Long,
    val presence: Int?,
    val stars: Int?,
    val comment: String?,
    val impediment: String?
) {
    companion object {
        fun fromMessage(msg: CheckpointUpdatedV1): CheckpointUpdatedEvent {
            return CheckpointUpdatedEvent(
                msg.checkpointId,
                msg.userId,
                msg.sessionId,
                msg.presence,
                msg.stars,
                msg.comment,
                msg.impediment
            )
        }
    }
}