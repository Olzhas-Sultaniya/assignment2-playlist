public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // Normal cases (4)
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("artist valid fields, isActiveIn, and toString",
                a1.getName().equals("Aru Nova")
                        && a1.getGenre().equals("pop")
                        && a1.getDebutYear() == 2018
                        && a1.isActiveIn(2025)
                        && !a1.isActiveIn(2017)
                        && a1.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Olzhas", a1, 185);
        s1.play();
        s1.play();
        boolean likedOnce = s1.like();
        check("song play, like, likeRate as double, and duration",
                likedOnce
                        && s1.getPlays() == 2
                        && s1.getLikes() == 1
                        && Math.abs(s1.likeRate() - 0.5) < 0.0001
                        && s1.duration().equals("3:05"));

        Song s2 = new Song("Night Drive", a1, 200);
        Song s3 = new Song("Dawn", a1, 100);
        Playlist p = new Playlist("Mix", 5);
        p.add(s1);
        p.add(s2);
        p.add(s3);
        p.playAll();
        boolean moved = p.moveUp(2);
        Song removed = p.remove(1);
        check("playlist add, playAll, totalSeconds, moveUp, and remove without gaps",
                moved
                        && removed == s3
                        && p.getCount() == 2
                        && p.get(0) == s1
                        && p.get(1) == s2
                        && p.get(2) == null
                        && p.totalSeconds() == 385
                        && s1.getPlays() == 3
                        && s2.getPlays() == 1);

        Playlist p2 = new Playlist("Second", 3);
        Song tieA = new Song("Tie A", a1, 120);
        Song tieB = new Song("Tie B", a1, 120);
        tieA.play();
        tieB.play();
        p2.add(tieA);
        p2.add(tieB);
        p2.add(s1);
        Playlist p3 = new Playlist("Third", 2);
        p3.add(s1);
        p3.playAll();
        check("mostPlayed returns highest or first on tie and shared song syncs",
                p2.mostPlayed() == s1
                        && p3.get(0).getPlays() == p2.get(2).getPlays()
                        && p2.remove(2) == s1
                        && p2.mostPlayed() == tieA);

        // Boundary cases (4)
        Artist minYear = new Artist("Classic", "jazz", 1900);
        Artist maxYear = new Artist("Modern", "indie", 2026);
        check("artist debutYear boundaries 1900 and 2026",
                minYear.getDebutYear() == 1900
                        && minYear.isActiveIn(1900)
                        && maxYear.getDebutYear() == 2026
                        && maxYear.isActiveIn(2026));

        Song minSong = new Song("Short", a1, 1);
        Song maxSong = new Song("Long", a1, 3600);
        check("song seconds boundaries 1 and 3600",
                minSong.getSeconds() == 1
                        && minSong.duration().equals("0:01")
                        && maxSong.getSeconds() == 3600
                        && maxSong.duration().equals("60:00"));

        Song likeTest = new Song("Like Cap", a1, 180);
        boolean likeBeforePlay = likeTest.like();
        likeTest.play();
        boolean firstLike = likeTest.like();
        boolean secondLike = likeTest.like();
        check("song like allows at most one like per play",
                !likeBeforePlay
                        && firstLike
                        && !secondLike
                        && likeTest.getPlays() == 1
                        && likeTest.getLikes() == 1);

        Playlist tiny = new Playlist("Tiny", 0);
        Playlist huge = new Playlist("Huge", 150);
        boolean moveZero = p.moveUp(0);
        boolean moveOne = p.moveUp(1);
        check("playlist capacity clamped to 1..100 and moveUp boundary",
                tiny.getCapacity() == 1
                        && huge.getCapacity() == 100
                        && !moveZero
                        && moveOne
                        && p.get(0) == s2
                        && p.get(1) == s1);

        // Invalid cases (4)
        Artist badArtist = new Artist("  ", null, 1899);
        Artist futureArtist = new Artist(null, "", 2027);
        check("artist invalid values become defaults and year 0",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2025)
                        && badArtist.toString().equals("Unknown artist (other)")
                        && futureArtist.getDebutYear() == 0);

        Song badSongLow = new Song("  ", null, 0);
        Song badSongHigh = new Song(null, a1, 3601);
        check("song invalid values become defaults and unknown length",
                badSongLow.getTitle().equals("Untitled")
                        && badSongLow.getArtist().getName().equals("Unknown artist")
                        && badSongLow.getSeconds() == 0
                        && badSongLow.duration().equals("-:--")
                        && badSongLow.likeRate() == 0.0
                        && badSongHigh.getTitle().equals("Untitled")
                        && badSongHigh.getSeconds() == 0);

        Playlist capOne = new Playlist("", 1);
        boolean addedFirst = capOne.add(s1);
        boolean addedNull = capOne.add(null);
        boolean addedFull = capOne.add(s2);
        Playlist dupCheck = new Playlist("Dup", 5);
        dupCheck.add(s1);
        boolean addedDup = dupCheck.add(s1);
        check("playlist rejects null, full, and duplicate object",
                capOne.getName().equals("New playlist")
                        && addedFirst
                        && !addedNull
                        && !addedFull
                        && !addedDup
                        && dupCheck.getCount() == 1);

        Playlist empty = new Playlist("Empty", 3);
        check("playlist invalid indices and empty mostPlayed",
                empty.get(-1) == null
                        && empty.get(0) == null
                        && empty.remove(-1) == null
                        && empty.remove(0) == null
                        && !empty.moveUp(0)
                        && !empty.moveUp(1)
                        && empty.mostPlayed() == null);

        // Defensive copy check (1)
        Song[] snapshot = p.getSongs();
        Song originalFirst = p.get(0);
        snapshot[0] = null;
        check("getSongs returns a defensive copy of length count",
                snapshot.length == p.getCount()
                        && p.get(0) == originalFirst
                        && p.get(0) != null);

        System.out.println("Summary: " + passed + " passed, " + failed + " failed");
    }
}
