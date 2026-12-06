package com.example.transports.app;

import com.example.transports.service.AlertsServiceImpl;
import com.example.transports.service.GtfsFeedsCatalogServiceImpl;
import com.example.transports.service.LineServiceImpl;
import com.example.transports.service.NextDeparturesServiceImpl;
import com.example.transports.service.PedestrianMatrixServiceImpl;
import com.example.transports.service.PedestrianRouteServiceImpl;
import com.example.transports.service.RawVehiclePositionsServiceImpl;
import com.example.transports.service.RoutesServiceImpl;
import com.example.transports.service.StopsInRadiusServiceImpl;
import com.example.transports.service.TripServiceImpl;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public final class ServerMain {
    private ServerMain() {
    }

    public static void main(String[] args) throws Exception {
        int port = getPort(args);
        Server server = ServerBuilder.forPort(port)
            .addService(new AlertsServiceImpl())
            .addService(new GtfsFeedsCatalogServiceImpl())
            .addService(new LineServiceImpl())
            .addService(new NextDeparturesServiceImpl())
            .addService(new PedestrianMatrixServiceImpl())
            .addService(new PedestrianRouteServiceImpl())
            .addService(new RawVehiclePositionsServiceImpl())
            .addService(new RoutesServiceImpl())
            .addService(new StopsInRadiusServiceImpl())
            .addService(new TripServiceImpl())
            .build()
            .start();

        System.out.println("gRPC server started on port " + port);
        server.awaitTermination();
    }

    private static int getPort(String[] args) {
        String portValue = getArgument(args, "--port");
        if (portValue == null) {
            portValue = System.getenv().getOrDefault("GRPC_PORT", "8443");
        }
        return Integer.parseInt(portValue);
    }

    private static String getArgument(String[] args, String name) {
        for (int i = 0; i < args.length - 1; i++) {
            if (name.equals(args[i])) {
                return args[i + 1];
            }
        }
        return null;
    }
}
