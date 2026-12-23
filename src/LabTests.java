public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);

        // Normal cases
        check("normal: artist toString", a.toString().equals("Aru Nova (pop, since 2018)"));
        check("normal: duration 185 is 3:05", new Song("A", a, 185).duration().equals("3:05"));
        Song s = new Song("B", a, 100);
        s.play();
        s.play();
        check("normal: like after play", s.like());
        check("normal: likeRate is 0.5", s.likeRate() == 0.5);
        Playlist p = new Playlist("Test", 3);
        Song t = new Song("C", a, 50);
        p.add(s);
        p.add(t);
        check("normal: totalSeconds", p.totalSeconds() == 150);
        check("normal: mostPlayed", p.mostPlayed() == s);
        check("normal: moveUp", p.moveUp(1) && p.get(0) == t);

        // Boundary cases
        check("boundary: year 1900 kept", new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("boundary: year 2027 unknown", new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("boundary: 3600 s kept", new Song("X", a, 3600).getSeconds() == 3600);
        check("boundary: 3601 s unknown", new Song("X", a, 3601).getSeconds() == 0);
        check("boundary: capacity 101 becomes 100", new Playlist("X", 101).getCapacity() == 100);
        check("boundary: capacity 0 becomes 1", new Playlist("X", 0).getCapacity() == 1);

        // Invalid cases
        check("invalid: blank artist name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("invalid: null artist in song",
                new Song("X", null, 10).getArtist().getName().equals("Unknown artist"));
        check("invalid: like without plays", !new Song("X", a, 10).like());
        check("invalid: add null", !p.add(null));
        check("invalid: add duplicate", !p.add(s));
        check("invalid: remove bad index", p.remove(5) == null);
        check("invalid: moveUp(0)", !p.moveUp(0));

        // Copy check
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("copy: getSongs() does not change the playlist", p.get(0) == t);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
