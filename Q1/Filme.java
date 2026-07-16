package Q1;

public class Filme implements ProdutoCatalogo {
    private String nome;
    private double preco;
    private int duracao;

    public Filme(String nome, double preco, int duracao) {
        this.nome = nome; this.preco = preco; this.duracao = duracao;
    }
    @Override public double getPreco() { return preco; }
    @Override public int getDuracao() { return duracao; }
}