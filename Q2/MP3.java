package Q2;

public class MP3 implements MidiaElement {
    public String nome;
    public double tamanhoMegaBytes;

    public MP3(String nome, double tamanho) { 
        this.nome = nome; 
        this.tamanhoMegaBytes = tamanho; 
    }
    
    @Override
    public void accept(PlaylistVisitor visitor) { 
        visitor.visit(this); 
    }
}