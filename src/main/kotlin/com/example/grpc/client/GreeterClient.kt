package com.example.grpc.client

import com.example.grpc.GreeterGrpcKt
import com.example.grpc.HelloRequest
import io.grpc.ManagedChannel
import io.grpc.ManagedChannelBuilder
import kotlinx.coroutines.runBlocking
import org.slf4j.LoggerFactory

class GreeterClient(private val channel: ManagedChannel) {
    private val stub: GreeterGrpcKt.GreeterCoroutineStub = GreeterGrpcKt.GreeterCoroutineStub(channel)
    private val logger = LoggerFactory.getLogger(GreeterClient::class.java)

    suspend fun greet(name: String) {
        logger.info("Will try to greet $name ...")
        val request = HelloRequest.newBuilder().setName(name).build()
        val response = stub.sayHello(request)
        logger.info("Greeting: ${response.message}")
    }

    fun shutdown() {
        channel.shutdownNow()
    }
}

fun main(args: Array<String>) {
    val target = if (args.isNotEmpty()) args[0] else "localhost:50051"
    val channel = ManagedChannelBuilder.forTarget(target)
        .usePlaintext()
        .build()

    try {
        val client = GreeterClient(channel)
        val user = if (args.size > 1) args[1] else "World"
        runBlocking {
            client.greet(user)
        }
    } finally {
        channel.shutdown()
    }
}

