package com.example.order_service;

import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
public class GreetingImpl extends GreetingServiceGrpc.GreetingServiceImplBase {

    @Override
    public void sayHello(GreetingRequest request, StreamObserver<GreetingResponse> responseObserver) {
        log.info("Received request: {}", request);
        GreetingResponse greetingResponse = GreetingResponse.newBuilder()
                .setMessage("Hello " + request.getName()).build();

        responseObserver.onNext(greetingResponse);

        responseObserver.onCompleted();
    }
}
