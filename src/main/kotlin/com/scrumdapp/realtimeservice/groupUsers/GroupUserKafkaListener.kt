package com.scrumdapp.realtimeservice.groupUsers

import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserAddedV1
import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserRemovedV1
import com.scrumdapp.pkgs.kafka.messages.groups.GroupUserUpdatedV1
import com.scrumdapp.realtimeservice.groupUsers.dto.GroupUserAdded
import com.scrumdapp.realtimeservice.groupUsers.dto.GroupUserRemoved
import com.scrumdapp.realtimeservice.groupUsers.dto.GroupUserUpdated
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.stereotype.Controller
import tools.jackson.databind.ObjectMapper

@Controller
class GroupUserKafkaListener(
    val template: SimpMessagingTemplate
) {
    @KafkaListener(topics = ["com.scrumdapp.groups.user_added.v1"])
    fun userAddedToGroup(@Payload data: GroupUserAddedV1) {
        template.convertAndSend("/groups/${data.groupId}/users.added", GroupUserAdded.fromMessage(data))
    }

    @KafkaListener(topics = ["com.scrumdapp.groups.user_updated.v1"])
    fun groupUserUpdated(@Payload data: GroupUserUpdatedV1) {
        template.convertAndSend("/groups/${data.groupId}/users.updated", GroupUserUpdated.fromMessage(data))
    }

    @KafkaListener(topics = ["com.scrumdapp.groups.user_removed.v1"])
    fun userRemovedFromGroup(@Payload data: GroupUserRemovedV1) {
        template.convertAndSend("/groups/${data.groupId}/users.removed", GroupUserRemoved.fromMessage(data))
    }
}