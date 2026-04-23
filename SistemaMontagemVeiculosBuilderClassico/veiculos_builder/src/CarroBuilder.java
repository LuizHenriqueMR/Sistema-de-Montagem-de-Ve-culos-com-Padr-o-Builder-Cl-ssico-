public class CarroBuilder extends VeiculoBuilder {
    @Override
    public void construirMotor() {
        veiculo.setTipo("Carro");
        veiculo.setMotor("Motor 1.6 Flex");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Automática de 6 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Prata");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas(4);
    }
}
