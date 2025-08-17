import br.eng.eaa.server.GrpcServer;
import br.eng.eaa.service.VeiculoService;

public class Demo2 {
    public static void main(String[] args) {
        GrpcServer.create(6565, builder -> {
            builder.addService(new VeiculoService());
        }).start().await();
    }
}
