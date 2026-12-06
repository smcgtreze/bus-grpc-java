package com.example.transports.app;

import com.example.transports.Key;
import com.example.transports.NextDeparturesRequest;
import com.example.transports.NextDeparturesResponse;
import com.example.transports.app.Util;
import com.example.transports.service.NextDeparturesServiceImpl;

import io.grpc.stub.StreamObserver;

public class Main {
    public static void main(String[] args) throws Exception {
        ServerMain.main(args);
    }
}


