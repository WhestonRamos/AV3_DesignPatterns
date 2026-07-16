package Q2;

public class ExportadorXMLVisitor implements PlaylistVisitor {
    private StringBuilder xml = new StringBuilder("<playlist>\n");

    @Override 
    public void visit(MP3 mp3) { 
        xml.append("  <mp3><nome>").append(mp3.nome).append("</nome></mp3>\n"); 
    }
    
    @Override 
    public void visit(VideoClipe video) { 
        xml.append("  <video><titulo>").append(video.titulo).append("</titulo></video>\n"); 
    }

    public String getXML() { 
        return xml.append("</playlist>").toString(); 
    }
}