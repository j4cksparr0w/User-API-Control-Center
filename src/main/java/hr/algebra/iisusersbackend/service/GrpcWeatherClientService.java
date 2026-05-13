package hr.algebra.iisusersbackend.service;

import hr.algebra.iisusersbackend.grpc.WeatherRequest;
import hr.algebra.iisusersbackend.grpc.WeatherResponse;
import hr.algebra.iisusersbackend.grpc.WeatherServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Service;

@Service
public class GrpcWeatherClientService {

    public WeatherResponse getTemperature(String city) {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        try {
            WeatherServiceGrpc.WeatherServiceBlockingStub stub = WeatherServiceGrpc.newBlockingStub(channel);

            WeatherRequest request = WeatherRequest.newBuilder()
                    .setCity(city)
                    .build();

            return stub.getTemperature(request);
        } finally {
            channel.shutdown();
        }
    }
}