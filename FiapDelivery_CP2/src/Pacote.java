/**
 * Representa um pacote que será transportado pelo sistema FiapDelivery.
 */
public class Pacote {
    private String codigo;
    private double pesoKg;
    private String status;

    public Pacote(String codigo, double pesoKg, String status) {
        setCodigo(codigo);
        setPesoKg(pesoKg);
        setStatus(status);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do pacote não pode ser vazio.");
        }
        this.codigo = codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
        this.pesoKg = pesoKg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("O status não pode ser vazio.");
        }
        this.status = status;
    }

    public void alterarStatus(String novoStatus) {
        setStatus(novoStatus);
    }
}
