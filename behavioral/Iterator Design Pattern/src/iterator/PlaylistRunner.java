package iterator;

public class PlaylistRunner {

    public static void main(String[] args) {

        // Playlist yaratamiz
        Playlist playlist = new Playlist();

        // Qo'shiqlar qo'shamiz
        playlist.addSong(new Song("Blinding Lights", "The Weeknd", 200));
        playlist.addSong(new Song("Shape of You", "Ed Sheeran", 234));
        playlist.addSong(new Song("Believer", "Imagine Dragons", 204));
        playlist.addSong(new Song("Perfect", "Ed Sheeran", 263));
        playlist.addSong(new Song("Starboy", "The Weeknd", 230));

        // Iterator yaratamiz
        Iterator iterator = playlist.getIterator();

        System.out.println("===== MUSIC PLAYLIST =====");

        // Barcha qo'shiqlarni chiqaramiz
        while (iterator.hasNext()) {

            Song song = iterator.next();

            song.displayInfo();

            System.out.println("-------------------------");
        }

        System.out.println("All songs have been displayed!");
    }
}