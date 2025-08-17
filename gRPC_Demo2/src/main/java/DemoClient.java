import br.eng.eaa.grpc.VeiculoRequest;
import br.eng.eaa.grpc.VeiculoServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class DemoClient {

    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 6565).usePlaintext().build();
        VeiculoServiceGrpc.VeiculoServiceBlockingStub stub = VeiculoServiceGrpc.newBlockingStub(channel);
        var request = VeiculoRequest.newBuilder().setPlaca("AAA-1234").build();
        var response = stub.consultarVeiculo(request);
        System.out.println(response);
    }
}
