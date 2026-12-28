/**
 * MusicPlaylist.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

public class MusicPlaylist {

    private SongNode head;
    private SongNode tail;
    private SongNode current; // the song playing now

    public MusicPlaylist() {
        head = null;
        tail = null;
        current = null;
    }

    public void addSong(String title) {
        SongNode newNode = new SongNode(title);
        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
            return;
        }
        newNode.prev = tail;
        tail.next = newNode;
        tail = newNode;
    }

    public void removeSong(String title) {
        SongNode song = head;
        while (song != null && !song.title.equals(title)) {
            song = song.next;
        }
        if (song == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        // if the playing song is removed, move to the next one (or the previous)
        if (song == current) {
            if (song.next != null) {
                current = song.next;
            } else {
                current = song.prev;
            }
        }

        if (song == head) {
            head = song.next;
        } else {
            song.prev.next = song.next;
        }

        if (song == tail) {
            tail = song.prev;
        } else {
            song.next.prev = song.prev;
        }
        System.out.println("Removed: " + title);
    }

    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }

    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Playing: " + current.title);
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }

    public void displayCurrentSong() {
        if (current == null) {
            System.out.println("No song is playing.");
        } else {
            System.out.println("Current Song: " + current.title);
        }
    }

    public void displayPlaylist() {
        SongNode song = head;
        while (song != null) {
            System.out.print(song.title + " <-> ");
            song = song.next;
        }
        System.out.println("END");
    }
}
