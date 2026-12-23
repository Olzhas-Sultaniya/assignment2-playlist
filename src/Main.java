public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist tamerlan = new Artist("Tamerlan", "rock", 2021);

        Song s1 = new Song("Olzhas", aru, 185);
        Song s2 = new Song("Night Drive", aru, 212);
        Song s3 = new Song("Steppe Wind", tamerlan, 240);
        Song s4 = new Song("Sunrise", tamerlan, 175);

        System.out.println("=== Artists ===");
        System.out.println(aru);
        System.out.println(tamerlan);
        System.out.println("Same artist object for s1 and s2: " + (s1.getArtist() == s2.getArtist()));
        System.out.println();

        Artist invalidArtist = new Artist("   ", null, 1850);
        Song invalidSong = new Song("", null, 5000);
        System.out.println("=== Invalid Input ===");
        System.out.println("Invalid artist -> " + invalidArtist);
        System.out.println("Invalid song   -> " + invalidSong);
        System.out.println();

        Playlist morning = new Playlist("Morning", 5);
        morning.add(s1);
        morning.add(s2);
        morning.add(s3);

        Playlist workout = new Playlist("Workout", 5);
        workout.add(s1);
        workout.add(s4);

        morning.playAll();
        morning.playAll();
        workout.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("=== Reports After playAll() and like() ===");
        morning.printReport();
        System.out.printf("Like rate for %s: %.2f%n", s1.getTitle(), s1.likeRate());
        System.out.println();
        workout.printReport();
        System.out.println();

        System.out.println("=== Shared Song Proof ===");
        System.out.println("Same object in both playlists: " + (morning.get(0) == workout.get(0)));
        System.out.println("Plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Plays in Workout: " + workout.get(0).getPlays());
        System.out.println();

        System.out.println("=== moveUp, remove, mostPlayed ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        boolean moved = morning.moveUp(2);
        System.out.println("moveUp(2) on Morning: " + moved);
        Song removed = morning.remove(1);
        System.out.println("Removed index 1 from Morning: " + removed);
        morning.printReport();
        System.out.println();

        System.out.println("=== getSongs() Copy Proof ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] set to null -> " + copy[0]);
        System.out.println("morning.get(0) still -> " + morning.get(0));
    }
}
