package com.scrumdapp.realtimeservice.groupUsers.dto

import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserUpdatedV1

data class GroupUserUpdated(
    val groupId: Long,
    val userId: Long,
    val isGhost: Boolean,
) {
    companion object {
        fun fromMessage(message: GroupUserUpdatedV1): GroupUserUpdated {
            return GroupUserUpdated(
                message.groupId,
                message.userId,
                message.isGhost
            )
        }
    }
}