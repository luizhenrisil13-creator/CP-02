/**
 * Representa um caminhão usado para entregas maiores.
 */
public class Caminhao extends Veiculo {
    private int quantidadeEixos;

    public Caminhao(String placa, double capacidadeKg, int quantidadeEixos) {
        super(placa, capacidadeKg);
        setQuantidadeEixos(quantidadeEixos);
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }

    public void setQuantidadeEixos(int quantidadeEixos) {
        if (quantidadeEixos <= 0) {
            throw new IllegalArgumentException("A quantidade de eixos deve ser maior que zero.");
        }
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override
    public String getTipo() {
        return "Caminhão";
    }
}
