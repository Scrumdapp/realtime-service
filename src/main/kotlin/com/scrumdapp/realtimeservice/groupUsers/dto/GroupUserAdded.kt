package com.scrumdapp.realtimeservice.groupUsers.dto

import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserAddedV1

data class GroupUserAdded(
    val groupId: Long,
    val userId: Long,
    val isGhost: Boolean,
    val isOwner: Boolean,
) {
    companion object {
        fun fromMessage(event: GroupUserAddedV1): GroupUserAdded {
            return GroupUserAdded(
                event.groupId,
                event.userId,
                event.isGhost,
                event.isOwner
            )
        }
    }
}