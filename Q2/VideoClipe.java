package Q2;

public class VideoClipe implements MidiaElement {
    public String titulo;
    public double bandaConsumidaMbps;

    public VideoClipe(String titulo, double banda) { 
        this.titulo = titulo; 
        this.bandaConsumidaMbps = banda; 
    }
    
    @Override
    public void accept(PlaylistVisitor visitor) { 
        visitor.visit(this); 
    }
}