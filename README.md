# Kotlin gRPC Project

A simple Kotlin gRPC project demonstrating basic server and client implementation with Kotlin 2.3.0 and Gradle 8.5.

## Project Structure

```
grpc-kotlin/
├── build.gradle.kts              # Gradle build configuration
├── settings.gradle.kts           # Gradle settings
├── gradlew                        # Gradle wrapper (Unix/Linux/Mac)
├── gradlew.bat                    # Gradle wrapper (Windows)
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar     # Gradle wrapper JAR
│       └── gradle-wrapper.properties
├── src/
│   └── main/
│       ├── proto/
│       │   └── greeter.proto     # Protocol Buffer definitions
│       └── kotlin/
│           └── com/example/grpc/
│               ├── server/
│               │   ├── GreeterServer.kt    # Server implementation
│               │   └── GreeterImpl.kt       # Service implementation
│               └── client/
│                   └── GreeterClient.kt    # Client implementation
└── README.md
```

## Requirements

- Java 11 or higher
- Gradle 8.5 (included via wrapper)
- Kotlin 2.3.0

## Building the Project

```bash
./gradlew build
```

This will:
1. Download Gradle 8.5 (first time only)
2. Generate Kotlin code from the `.proto` file using protoc
3. Compile the Kotlin code with Kotlin 2.3.0
4. Create the JAR files

## Running the Server

```bash
./gradlew run
```

The server will start on `localhost:50051` and display:
```
[main] INFO com.example.grpc.server.GreeterServer - Server started, listening on 50051
```

To run on a different port:
```bash
./gradlew run --args="50052"
```

## Running the Client

In a separate terminal:

```bash
./gradlew runClient
```

The client will connect to the server and display:
```
[main] INFO com.example.grpc.client.GreeterClient - Will try to greet World ...
[main] INFO com.example.grpc.client.GreeterClient - Greeting: Hello, World!
```

To greet a specific person:
```bash
./gradlew runClient --args="localhost:50051 Alice"
```

To connect to a different server:
```bash
./gradlew runClient --args="192.168.1.100:50051 Bob"
```

## Project Details

### Proto Definition
The `greeter.proto` file defines:
- **Greeter Service**: A simple service with one RPC method
- **SayHello**: Takes a `HelloRequest` (name) and returns a `HelloReply` (greeting message)

### Server Implementation
- Runs on port 50051 by default
- Implements the `GreeterImpl` service
- Uses Kotlin coroutines for async operations
- Includes logging for debugging

### Client Implementation
- Connects to the server using a managed channel
- Makes a gRPC call to `SayHello`
- Prints the response message
- Properly closes the channel on shutdown

## Dependencies

- **gRPC**: Core gRPC libraries for Java
- **gRPC Kotlin**: Kotlin-specific gRPC stubs and coroutine support
- **Protobuf**: Protocol Buffer runtime and code generation
- **Coroutines**: Kotlin coroutines for async/await patterns
- **Logback**: Logging framework

## Example Output

### Server
```
[main] INFO com.example.grpc.server.GreeterServer - Server started, listening on 50051
[grpc-default-executor-0] INFO com.example.grpc.server.GreeterImpl - Received request from: World
[grpc-default-executor-0] INFO com.example.grpc.server.GreeterImpl - Sending response: Hello, World!
```

### Client
```
[main] INFO com.example.grpc.client.GreeterClient - Will try to greet World ...
[main] INFO com.example.grpc.client.GreeterClient - Greeting: Hello, World!
```

