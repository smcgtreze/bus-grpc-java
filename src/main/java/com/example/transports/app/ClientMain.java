package com.example.transports.app;

import com.example.transports.Key;
import com.example.transports.NextDeparturesRequest;
import com.example.transports.NextDeparturesResponse;
import com.example.transports.NextDeparturesServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public final class ClientMain {
    private ClientMain() {
    }

    public static void main(String[] args) throws Exception {
        String target = getArgument(args, "--target");
        String host = getArgument(args, "--capi-host");
        String apiKey = getArgument(args, "--capi-key");
        String location = getArgument(args, "--location");
        String countryIso = getArgument(args, "--country");
        String regionName = getArgument(args, "--region");
        int capiPort = Integer.parseInt(
            getArgumentOrEnv(args, "--capi-port", "CAPI_PORT", "8443"));

        if (target == null) {
            target = System.getenv().getOrDefault("GRPC_TARGET", "localhost:8443");
        }
        if (host == null) {
            host = System.getenv().getOrDefault("CAPI_HOST", "busmaps.com");
        }
        if (apiKey == null) {
            apiKey = System.getenv("CAPI_KEY");
        }
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException(
                "Set CAPI_KEY or pass --capi-key.");
        }
        if (location == null) {
            location = "53.535402,-2.523009";
        }
        if (countryIso == null) {
            countryIso = "GBR";
        }

        ManagedChannel channel = ManagedChannelBuilder.forTarget(target)
            .usePlaintext()
            .build();

        try {
            NextDeparturesServiceGrpc.NextDeparturesServiceBlockingStub stub =
                NextDeparturesServiceGrpc.newBlockingStub(channel);

            NextDeparturesRequest.Builder request = NextDeparturesRequest.newBuilder()
                .setLocation(location)
                .setCountryIso(countryIso)
                .setKey(Key.newBuilder()
                    .setCapiHost(host)
                    .setApiKey(apiKey)
                    .setPort(capiPort)
                    .build());
            if (regionName != null) {
                request.setRegionName(regionName);
            }

            long startedAt = System.nanoTime();
            NextDeparturesResponse response = stub.getNextDepartures(request.build());
            System.out.printf(
                "Client received response in %.3f ms%n",
                (System.nanoTime() - startedAt) / 1_000_000.0);
            Util.printMessage(response);
        } finally {
            channel.shutdownNow();
        }
    }

    private static String getArgumentOrEnv(
            String[] args, String name, String environmentName, String defaultValue) {
        String argument = getArgument(args, name);
        if (argument != null) {
            return argument;
        }
        return System.getenv().getOrDefault(environmentName, defaultValue);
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
