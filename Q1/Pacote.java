package Q1;
import java.util.ArrayList;
import java.util.List;

public class Pacote implements ProdutoCatalogo {
    private String nome;
    private List<ProdutoCatalogo> itens = new ArrayList<>();

    public Pacote(String nome) { this.nome = nome; }
    
    public void adicionar(ProdutoCatalogo p) { itens.add(p); }
    public void remover(ProdutoCatalogo p) { itens.remove(p); }

    @Override
    public double getPreco() {
        return itens.stream().mapToDouble(ProdutoCatalogo::getPreco).sum();
    }

    @Override
    public int getDuracao() {
        return itens.stream().mapToInt(ProdutoCatalogo::getDuracao).sum();
    }
}