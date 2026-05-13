package hr.algebra.iisusersbackend.grpcserver;

import hr.algebra.iisusersbackend.dto.DhmzWeatherItem;
import hr.algebra.iisusersbackend.grpc.WeatherItem;
import hr.algebra.iisusersbackend.grpc.WeatherRequest;
import hr.algebra.iisusersbackend.grpc.WeatherResponse;
import hr.algebra.iisusersbackend.grpc.WeatherServiceGrpc;
import hr.algebra.iisusersbackend.service.DhmzWeatherService;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherGrpcServerService extends WeatherServiceGrpc.WeatherServiceImplBase {

    private final DhmzWeatherService dhmzWeatherService;

    public WeatherGrpcServerService(DhmzWeatherService dhmzWeatherService) {
        this.dhmzWeatherService = dhmzWeatherService;
    }

    @Override
    public void getTemperature(WeatherRequest request, StreamObserver<WeatherResponse> responseObserver) {
        List<DhmzWeatherItem> temperatures = dhmzWeatherService.findTemperatures(request.getCity());

        WeatherResponse.Builder response = WeatherResponse.newBuilder();

        for (DhmzWeatherItem item : temperatures) {
            response.addItems(WeatherItem.newBuilder()
                    .setCity(item.getCity())
                    .setTemperature(item.getTemperature())
                    .build());
        }

        if (temperatures.isEmpty()) {
            response.setMessage("No city found for: " + request.getCity());
        } else {
            response.setMessage("Found " + temperatures.size() + " result(s)");
        }

        responseObserver.onNext(response.build());
        responseObserver.onCompleted();
    }
}