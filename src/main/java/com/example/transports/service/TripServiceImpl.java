package com.example.transports.service;

import com.example.transports.TripRequest;
import com.example.transports.TripResponse;
import com.example.transports.TripServiceGrpc;
import com.google.protobuf.Message;
import io.grpc.stub.StreamObserver;

public class TripServiceImpl extends TripServiceGrpc.TripServiceImplBase
        implements ServiceImpl<TripRequest, TripResponse> {

    @Override
    public void getTrip(TripRequest request, StreamObserver<TripResponse> responseObserver) {
        getService(request, responseObserver);
    }

    @Override
    public String getHttpArguments(TripRequest request) {
        String httpArguments = "";
        httpArguments = appendQueryParam(httpArguments, "trip_id", request.getTripId());
        httpArguments = appendQueryParam(httpArguments, "regionName", request.getRegionName());
        httpArguments = appendQueryParam(httpArguments, "lang", request.getLang());
        return httpArguments;
    }

    @Override
    public String getEndpoint() {
        return "trip";
    }

    @Override
    public String getCapiHost(TripRequest request) {
        return request.getKey().getCapiHost();
    }

    @Override
    public String getApiKey(TripRequest request) {
        return request.getKey().getApiKey();
    }

    @Override
    public Message.Builder newResponseBuilder() {
        return TripResponse.newBuilder();
    }
}
