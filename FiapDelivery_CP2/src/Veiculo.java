/**
 * Classe abstrata que representa um veículo usado nas entregas.
 */
public abstract class Veiculo {
    private String placa;
    private double capacidadeKg;

    public Veiculo(String placa, double capacidadeKg) {
        setPlaca(placa);
        setCapacidadeKg(capacidadeKg);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("A placa não pode ser vazia.");
        }
        this.placa = placa;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public void setCapacidadeKg(double capacidadeKg) {
        if (capacidadeKg <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        this.capacidadeKg = capacidadeKg;
    }

    public abstract String getTipo();
}
