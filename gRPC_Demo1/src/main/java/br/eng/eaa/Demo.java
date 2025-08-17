package br.eng.eaa;

import br.eng.eaa.grpc.Veiculo;

public class Demo {

    public static void main(String[] args) {
        Veiculo veiculo = Veiculo.newBuilder()
                .setId(1)
                .setModelo("Onix")
                .setMarca("GM")
                .setAno(2019)
                .build();
        System.out.println(veiculo);
    }
}
