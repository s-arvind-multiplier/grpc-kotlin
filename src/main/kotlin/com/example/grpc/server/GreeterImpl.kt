package com.example.grpc.server

import com.example.grpc.GreeterGrpcKt
import com.example.grpc.HelloReply
import com.example.grpc.HelloRequest
import org.slf4j.LoggerFactory

class GreeterImpl : GreeterGrpcKt.GreeterCoroutineImplBase() {
    private val logger = LoggerFactory.getLogger(GreeterImpl::class.java)

    override suspend fun sayHello(request: HelloRequest): HelloReply {
        logger.info("Received request from: ${request.name}")
        val message = "Hello, ${request.name}!"
        logger.info("Sending response: $message")
        return HelloReply.newBuilder()
            .setMessage(message)
            .build()
    }
}

