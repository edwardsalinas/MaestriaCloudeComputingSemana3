package com.example.netflix.streaming.v1;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public final class ServerMain {
  private ServerMain() {}

  public static void main(String[] args) throws IOException, InterruptedException {
    int port = 9090;
    Server server = ServerBuilder.forPort(port)
        .addService(new CatalogServiceImpl())
        .addService(new PlaybackServiceImpl())
        .build()
        .start();

    System.out.println("gRPC server running on port " + port);
    Runtime.getRuntime().addShutdownHook(new Thread(server::shutdown));
    server.awaitTermination();
  }
}
