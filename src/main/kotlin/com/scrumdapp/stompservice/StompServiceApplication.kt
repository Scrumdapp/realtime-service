package com.scrumdapp.stompservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class StompServiceApplication

fun main(args: Array<String>) {
    runApplication<StompServiceApplication>(*args)
}