package br.eng.eaa.server;

import br.eng.eaa.service.VeiculoService;
import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class GrpcServer2 {

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 50051;

        Server server = ServerBuilder.forPort(port)
                .addService(new VeiculoService())
                .build();

        server.start();

        System.out.println("Servidor GRPC iniciado na porta " + port);

        server.awaitTermination();
    }
}