public class CaminhaoBuilder extends VeiculoBuilder {
    @Override
    public void construirMotor() {
        veiculo.setTipo("Caminhão");
        veiculo.setMotor("Motor Diesel 6.7");
    }

    @Override
    public void construirTransmissao() {
        veiculo.setTransmissao("Manual reforçada de 12 marchas");
    }

    @Override
    public void pintar() {
        veiculo.setCor("Branco");
    }

    @Override
    public void montarRodas() {
        veiculo.setRodas(6);
    }
}
