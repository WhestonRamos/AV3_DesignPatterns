package Q1;

public class CarrinhoCliente {
    public static void main(String[] args) {
        Pacote serieBlackMirror = new PacoteBuilder("BlackMirror")
            .addEpisodio("Ep 1", 5.0, 45)
            .addEpisodio("Ep 2", 5.0, 50)
            .build();

        Pacote superPromocao = new PacoteBuilder("SciFi Black Friday")
            .addFilme("Matrix", 20.0, 120)
            .addSubPacote(serieBlackMirror) 
            .addFilme("Duna", 25.0, 150)
            .build();

        System.out.println("Preço Total da Promocao: R$ " + superPromocao.getPreco());
        System.out.println("Duração Total da Promocao: " + superPromocao.getDuracao() + " minutos");
    }
}