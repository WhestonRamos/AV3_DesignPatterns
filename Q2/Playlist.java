package Q2;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private List<MidiaElement> itens = new ArrayList<>();

    public void adicionar(MidiaElement m) { itens.add(m); }

    public void accept(PlaylistVisitor visitor) {
        for (MidiaElement item : itens) {
            item.accept(visitor);
        }
    }
}