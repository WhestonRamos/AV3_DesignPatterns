package Q2;

public interface PlaylistVisitor {
    void visit(MP3 mp3);
    void visit(VideoClipe video);
}