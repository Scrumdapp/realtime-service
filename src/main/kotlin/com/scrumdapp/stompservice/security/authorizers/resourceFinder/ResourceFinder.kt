package com.scrumdapp.stompservice.security.authorizers.resourceFinder

import com.scrumdapp.passportplugin.jwt.PassportContent
import com.scrumdapp.stompservice.security.authorizers.ObjectAuthorizationContext

interface ResourceFinder {
    fun findResource(passport: PassportContent, obj: ObjectAuthorizationContext): String
}