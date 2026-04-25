/**
 * Representa uma rota de entrega, associando um pacote a qualquer tipo de veículo.
 */
public class Rota {
    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        setPacote(pacote);
        setVeiculo(veiculo);
    }

    public Pacote getPacote() {
        return pacote;
    }

    public void setPacote(Pacote pacote) {
        if (pacote == null) {
            throw new IllegalArgumentException("A rota precisa de um pacote.");
        }
        this.pacote = pacote;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("A rota precisa de um veículo.");
        }
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        if (pacote.getPesoKg() > veiculo.getCapacidadeKg()) {
            System.out.println("O pacote excede a capacidade do veículo.");
            return;
        }

        pacote.alterarStatus("Em transporte");
        System.out.println("Levando pacote " + pacote.getCodigo()
                + " no veículo " + veiculo.getTipo()
                + " de placa " + veiculo.getPlaca());
    }
}
