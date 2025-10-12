package com.example.management_service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;


@Service
public class GreetingClient {

    @GrpcClient("greeting-service")
    private GreetingServiceGrpc.GreetingServiceBlockingStub greetingStub;

    public String sayHello(String name) {
        GreetingRequest request = GreetingRequest
                .newBuilder().setName(name).build();

        GreetingResponse response = greetingStub.sayHello(request);

        return response.getMessage();
    }
}
