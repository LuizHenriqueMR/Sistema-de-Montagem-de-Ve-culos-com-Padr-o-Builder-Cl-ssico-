public abstract class VeiculoBuilder {
    protected Veiculo veiculo;

    public void criarNovoVeiculo() {
        veiculo = new Veiculo();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public abstract void construirMotor();
    public abstract void construirTransmissao();
    public abstract void pintar();
    public abstract void montarRodas();
}
