package com.example.grpc.server

import io.grpc.Server
import io.grpc.ServerBuilder
import java.io.IOException
import org.slf4j.LoggerFactory

class GreeterServer(private val port: Int) {
    private var server: Server? = null
    private val logger = LoggerFactory.getLogger(GreeterServer::class.java)

    @Throws(IOException::class)
    fun start() {
        server = ServerBuilder.forPort(port)
            .addService(GreeterImpl())
            .build()
            .start()
        logger.info("Server started, listening on $port")
        Runtime.getRuntime().addShutdownHook(Thread {
            logger.info("*** shutting down gRPC server since JVM is shutting down")
            this@GreeterServer.stop()
            logger.info("*** server shut down")
        })
    }

    private fun stop() {
        server?.shutdown()
    }

    @Throws(InterruptedException::class)
    fun blockUntilShutdown() {
        server?.awaitTermination()
    }
}

fun main(args: Array<String>) {
    val port = if (args.isNotEmpty()) args[0].toInt() else 50051
    val server = GreeterServer(port)
    server.start()
    server.blockUntilShutdown()
}

