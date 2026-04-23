public class Montadora {
    public void montarVeiculo(VeiculoBuilder builder) {
        builder.criarNovoVeiculo();
        builder.construirMotor();
        builder.construirTransmissao();
        builder.pintar();
        builder.montarRodas();
    }
}
