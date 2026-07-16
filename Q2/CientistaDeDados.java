package Q2;

public class CientistaDeDados {
    public static void main(String[] args) {
        Playlist minhaPlaylist = new Playlist();
        minhaPlaylist.adicionar(new MP3("Musica1", 4.5));
        minhaPlaylist.adicionar(new VideoClipe("Clipe Pop", 15.0));

        LarguraDeBandaVisitor bandaVisitor = new LarguraDeBandaVisitor();
        minhaPlaylist.accept(bandaVisitor);
        System.out.println("Banda Total: " + bandaVisitor.getLarguraTotal());

        ExportadorXMLVisitor xmlVisitor = new ExportadorXMLVisitor();
        minhaPlaylist.accept(xmlVisitor);
        System.out.println("Saída XML:\n" + xmlVisitor.getXML());
    }
}