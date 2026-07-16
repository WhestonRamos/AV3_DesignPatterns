package Q2;

public class LarguraDeBandaVisitor implements PlaylistVisitor {
    private double larguraBandaTotal = 0;

    @Override 
    public void visit(MP3 mp3) { 
        larguraBandaTotal += (mp3.tamanhoMegaBytes * 0.5); 
    }
    
    @Override 
    public void visit(VideoClipe video) { 
        larguraBandaTotal += video.bandaConsumidaMbps; 
    }

    public double getLarguraTotal() { return larguraBandaTotal; }
}