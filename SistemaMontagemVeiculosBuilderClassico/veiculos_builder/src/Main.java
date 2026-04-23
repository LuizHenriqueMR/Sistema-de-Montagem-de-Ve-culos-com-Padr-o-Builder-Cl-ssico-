public class Main {
    public static void main(String[] args) {
        Montadora montadora = new Montadora();

        VeiculoBuilder carroBuilder = new CarroBuilder();
        montadora.montarVeiculo(carroBuilder);
        Veiculo carro = carroBuilder.getVeiculo();

        VeiculoBuilder caminhaoBuilder = new CaminhaoBuilder();
        montadora.montarVeiculo(caminhaoBuilder);
        Veiculo caminhao = caminhaoBuilder.getVeiculo();

        VeiculoBuilder motoBuilder = new MotoBuilder();
        montadora.montarVeiculo(motoBuilder);
        Veiculo moto = motoBuilder.getVeiculo();

        System.out.println("=== VEÍCULO 1 ===");
        System.out.println(carro);
        System.out.println();

        System.out.println("=== VEÍCULO 2 ===");
        System.out.println(caminhao);
        System.out.println();

        System.out.println("=== VEÍCULO 3 ===");
        System.out.println(moto);
    }
}
