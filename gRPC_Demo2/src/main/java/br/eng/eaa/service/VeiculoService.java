package br.eng.eaa.service;

import br.eng.eaa.grpc.VeiculoRequest;
import br.eng.eaa.grpc.VeiculoResponse;
import br.eng.eaa.grpc.VeiculoServiceGrpc;
import io.grpc.stub.StreamObserver;

public class VeiculoService extends VeiculoServiceGrpc.VeiculoServiceImplBase {

    @Override
    public void consultarVeiculo(VeiculoRequest request, StreamObserver<VeiculoResponse> responseObserver) {
        var response = VeiculoResponse.newBuilder()
                .setPlaca(request.getPlaca())
                .setModelo("Gol")
                .setMarca("Volkswagen")
                .setAno(2020)
                .setDisponivel(true)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
