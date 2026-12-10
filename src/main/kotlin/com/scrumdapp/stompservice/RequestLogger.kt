package com.scrumdapp.stompservice

import jakarta.servlet.FilterChain
import org.slf4j.LoggerFactory
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
@Order(org.springframework.core.Ordered.HIGHEST_PRECEDENCE)
class RequestLogger : OncePerRequestFilter() {
    private val logger = LoggerFactory.getLogger(RequestLogger::class.java)

    init {
        logger.info("Initializing Request Logger")
    }


    override fun doFilterInternal(request: jakarta.servlet.http.HttpServletRequest, response: jakarta.servlet.http.HttpServletResponse, filterChain: FilterChain) {
        val method = request.method
        val uri = request.requestURI
        val query = request.queryString

        logger.info("Incoming: {} {}{}", method, uri, if (query != null) "?$query" else "")

        filterChain.doFilter(request, response)

        val statusCode = response.status
        logger.info("Outgoing: HTTP {}", statusCode)
    }
}
