package dev.lilt.player.app;

import android.net.Uri;
import dev.lilt.player.Track;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** A rescan must notice every tag the screens use, or a retagged file stays stale until a restart. */
public final class LibraryRescanTest {
    private static int checks;
    private static void check(boolean ok, String label) { checks++; if (!ok) throw new AssertionError(label); }

    private static List<Track> one(String title, long albumId, int number, String albumArtist) {
        Uri uri = Uri.parse("content://media/external/audio/media/1");
        return Collections.singletonList(new Track(uri.toString(), title, "Iris", "Second", uri, 60_000, albumId, number, 100, albumArtist));
    }

    public static void main(String[] args) {
        List<Track> before = one("Epsilon Way", 5, 2, "Iris");
        check(LibraryRepoImpl.sameTracks(before, one("Epsilon Way", 5, 2, "Iris")), "unchanged library");
        check(!LibraryRepoImpl.sameTracks(before, one("Epsilon", 5, 2, "Iris")), "title");
        check(!LibraryRepoImpl.sameTracks(before, one("Epsilon Way", 5, 9, "Iris")), "track number");
        check(!LibraryRepoImpl.sameTracks(before, one("Epsilon Way", 5, 2, "Various Artists")), "album artist");
        check(!LibraryRepoImpl.sameTracks(before, one("Epsilon Way", 6, 2, "Iris")), "album id");
        check(!LibraryRepoImpl.sameTracks(before, Arrays.asList(before.get(0), before.get(0))), "added song");
        System.out.println("LibraryRescanTest: " + checks + " checks passed");
    }
}
