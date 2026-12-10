package com.scrumdapp.stompservice.security

import com.scrumdapp.passportplugin.jwt.PassportService
import com.scrumdapp.stompservice.security.authorizers.passport
import com.scrumdapp.stompservice.security.authorizers.resourceFinder.VariableResourceFinder
import com.scrumdapp.stompservice.security.authorizers.valueMatchers.VerifyGroupAccess
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.messaging.support.ChannelInterceptor
import org.springframework.security.config.annotation.web.socket.EnableWebSocketSecurity
import org.springframework.security.messaging.access.intercept.MessageMatcherDelegatingAuthorizationManager

@Configuration
@EnableWebSocketSecurity
class WebsocketSecurityConfig {

    @Bean
    fun messageAuthorizationManager(
        passportService: PassportService,
        builder: MessageMatcherDelegatingAuthorizationManager.Builder
    ) = builder.apply {
<<<<<<<< HEAD:src/main/kotlin/com/scrumdapp/stompservice/security/WebsocketSecurityConfig.kt
        simpSubscribeDestMatchers("/groups/{groupId}/session.created").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
========
        simpSubscribeDestMatchers("/groups/{groupId}/sessions.created").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
>>>>>>>> main:src/main/kotlin/com/scrumdapp/realtimeservice/security/WebsocketSecurityConfig.kt
        simpSubscribeDestMatchers("/sessions/{groupId}/checkpoint.updated").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
        simpSubscribeDestMatchers("/groups/{groupId}/users.added").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
        simpSubscribeDestMatchers("/groups/{groupId}/users.updated").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
        simpSubscribeDestMatchers("/groups/{groupId}/users.removed").passport(passportService, VerifyGroupAccess(VariableResourceFinder("groupId")))
        simpSubscribeDestMatchers("/user/queue/errors").authenticated()
        nullDestMatcher().authenticated()
        anyMessage().denyAll()
    }.build()


    @Bean
    fun csrfChannelInterceptor(): ChannelInterceptor {
        return object : ChannelInterceptor {}
    }
}