import java.util.ArrayList;

public class view {
    public static void viewAllSongs(ArrayList<String> songs) {
        if (songs.isEmpty()) {
            System.out.println("No songs in playlist.");
        } else {
            System.out.println("Songs in playlist:");
            System.out.println(songs);
        }
    }
}
