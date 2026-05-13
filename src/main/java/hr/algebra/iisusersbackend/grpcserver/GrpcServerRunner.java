package hr.algebra.iisusersbackend.grpcserver;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class GrpcServerRunner implements ApplicationRunner, DisposableBean {

    private Server server;
    private final WeatherGrpcServerService weatherGrpcServerService;

    public GrpcServerRunner(WeatherGrpcServerService weatherGrpcServerService) {
        this.weatherGrpcServerService = weatherGrpcServerService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        server = ServerBuilder
                .forPort(9090)
                .addService(weatherGrpcServerService)
                .build()
                .start();

        System.out.println("gRPC server started on port 9090");
    }

    @Override
    public void destroy() {
        if (server != null) {
            server.shutdown();
        }
    }
}