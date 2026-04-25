public class Principal {
    public static void main(String[] args) {
        Veiculo caminhao = new Caminhao("ABC1234", 1500.0, 4);
        Veiculo moto = new Moto("XYZ9876", 25.0, true);

        Pacote pacoteGrande = new Pacote("BR999", 10.5, "Pendente");
        Pacote pacotePequeno = new Pacote("BR100", 2.0, "Pendente");

        Rota rotaCaminhao = new Rota(pacoteGrande, caminhao);
        Rota rotaMoto = new Rota(pacotePequeno, moto);

        rotaCaminhao.iniciarEntrega();
        rotaMoto.iniciarEntrega();
    }
}
