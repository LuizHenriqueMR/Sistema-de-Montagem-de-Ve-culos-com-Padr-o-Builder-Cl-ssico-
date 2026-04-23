public class MotoBuilder extends VeiculoBuilder {
    @Override
    public void construirMotor() {
        veiculo.setTipo("Moto");
        veiculo.setMotor("Motor 250cc");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual de 5 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Vermelha");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas(2);
    }
}
