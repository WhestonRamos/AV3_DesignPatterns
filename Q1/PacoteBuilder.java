package Q1;

public class PacoteBuilder {
    private Pacote pacoteAtual;

    public PacoteBuilder(String nomePacote) {
        this.pacoteAtual = new Pacote(nomePacote);
    }

    public PacoteBuilder addFilme(String nome, double preco, int duracao) {
        pacoteAtual.adicionar(new Filme(nome, preco, duracao));
        return this;
    }

    public PacoteBuilder addEpisodio(String nome, double preco, int duracao) {
        pacoteAtual.adicionar(new Episodio(nome, preco, duracao));
        return this;
    }

    public PacoteBuilder addSubPacote(Pacote subPacote) {
        pacoteAtual.adicionar(subPacote);
        return this;
    }

    public Pacote build() {
        return this.pacoteAtual;
    }
}