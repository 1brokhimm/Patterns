package iterator;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements Collection {

    private List<Song> songs = new ArrayList<>();

    public void addSong(Song song) {
        songs.add(song);
    }

    @Override
    public Iterator getIterator() {
        return new SongIterator(songs);
    }
}