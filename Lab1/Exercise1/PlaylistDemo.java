/**
 * PlaylistDemo.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class PlaylistDemo {

    public static void main(String[] args) {

        System.out.println("=== Playlist Track Demo ===\n");

        System.out.println("Default Track:");
        System.out.println(new Track());

        System.out.println("\nTitle-only track:");
        System.out.println(new Track("Neon Lights"));

        System.out.println("\nTitle + Artist Track:");
        System.out.println(new Track("Ocean Drive", "Midnight Pulse"));

        System.out.println("\nFull Track (non-explicit):");
        System.out.println(new Track("Raindrop Waltz", "Clara Voss", 210, false));

        System.out.println("\nInvalid Duration Test:");
        System.out.println(new Track("Broken Clock", "Static Noise", -5, false));

        System.out.println("\nGetter Test:");
        Track track = new Track("Stardust", "Stellar Echo", 242, true);
        System.out.println("Title:     " + track.getTitle());
        System.out.println("Artist:    " + track.getArtist());
        System.out.println("Duration:  " + track.getDurationFormatted());
        System.out.println("Explicit:  " + track.isExplicit());
    }
}
