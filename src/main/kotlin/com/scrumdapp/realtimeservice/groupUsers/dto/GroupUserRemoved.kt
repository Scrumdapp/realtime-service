package com.scrumdapp.realtimeservice.groupUsers.dto

import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserRemovedV1

data class GroupUserRemoved(
    val groupId: Long,
    val userId: Long,
) {
    companion object {
        fun fromMessage(message: GroupUserRemovedV1): GroupUserRemoved {
            return GroupUserRemoved(
                message.groupId,
                message.userId
            )
        }
    }
}