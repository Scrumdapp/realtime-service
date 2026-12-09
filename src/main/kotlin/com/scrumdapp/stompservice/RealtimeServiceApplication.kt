package com.scrumdapp.stompservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RealtimeServiceApplication

fun main(args: Array<String>) {
    runApplication<com.scrumdapp.stompservice.RealtimeServiceApplication>(*args)
}