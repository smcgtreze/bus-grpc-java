# transports

A Java transport data client and sample application using Maven, Protocol Buffers, and gRPC.

## Overview

This repository contains a Java project that consumes transport-related services using generated protobuf classes and gRPC. The sample `Main` class demonstrates both a direct HTTPS API request and a gRPC-style service call for next departures.

## Project Structure

- `pom.xml` - Maven build configuration with protobuf and gRPC plugin setup.
- `src/main/java` - Java source code.
- `src/main/proto` - Protocol Buffer service and message definitions.

## Requirements

- Java 17
- Maven 3.8+ (or compatible)
- Internet access for dependency download

## Build

From the project root:

```bash
mvn clean package
```

This will:
- compile Java sources
- run the protobuf plugin to generate Java classes from `.proto` files
- package project artifacts

## Run

Start the gRPC server on port 8443:

```bash
mvn exec:java -Dexec.mainClass="com.example.transports.app.ServerMain" -Dexec.args="--port 8443"
```

Run the sample client:

```bash
set CAPI_KEY=your-api-key
mvn exec:java -Dexec.mainClass="com.example.transports.app.ClientMain" -Dexec.args="--target localhost:8443 --location 53.535402,-2.523009 --country GBR"
```

The server exposes all existing transport service definitions. The client uses
`CAPI_KEY` and optional `CAPI_HOST`/`CAPI_PORT` environment variables unless
matching command-line options are supplied.

The blocking sample client prints the gRPC request round-trip duration after a
`NextDepartures` response is received.

## Usage

`Main` starts the gRPC server. Use `ServerMain` or `ClientMain` for explicit
server and client launch behavior. Upstream API credentials come from
`CAPI_KEY`, `CAPI_HOST`, and `CAPI_PORT`, or from the client command-line
options.

## Protobuf and gRPC

The project uses `protobuf-maven-plugin` to generate Java classes from the `.proto` files under `src/main/proto`.

Generated classes are placed in:
- `target/generated-sources/protobuf/java`

The plugin also generates gRPC service stubs using `protoc-gen-grpc-java`.

## Dependencies

Key dependencies include:

- `io.grpc:grpc-netty-shaded`
- `io.grpc:grpc-protobuf`
- `io.grpc:grpc-stub`
- `com.google.protobuf:protobuf-java`
- JUnit Jupiter for unit testing

## Notes

- The project is configured for Java 17.
- If running behind a proxy or different environment, ensure the Maven settings and network access allow dependency downloads.
- Update hardcoded API/host values in `Main` before using in production.
