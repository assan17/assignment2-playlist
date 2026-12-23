public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Larin", "rap", 2018);
        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        Playlist p = new Playlist("Mix", 3);
        p.add(a);
        p.add(b);
        p.add(c);

        // Normal cases
        check("duration 185 is 3:05", a.duration().equals("3:05"));
        check("totalSeconds is 345", p.totalSeconds() == 345);
        check("moveUp swaps two songs", p.moveUp(1) && p.get(0) == b && p.get(1) == a);
        check("remove leaves no gap", p.remove(0) == b && p.getCount() == 2
                && p.get(0) == a && p.get(1) == c);

        // Boundary cases
        check("debut year 1900 kept, 1899 unknown",
                new Artist("X", "pop", 1900).getDebutYear() == 1900
                        && new Artist("X", "pop", 1899).getDebutYear() == 0);
        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("X", 0).getCapacity() == 1
                        && new Playlist("X", 101).getCapacity() == 100);
        p.playAll();
        check("only one like per play", a.like() && !a.like() && a.getLikes() == 1);
        check("mostPlayed takes the first on a tie", p.mostPlayed() == a);

        // Invalid cases
        Song bad = new Song("", null, -1);
        check("invalid song is stored as unknown", bad.getTitle().equals("Untitled")
                && bad.getArtist().getName().equals("Unknown artist")
                && bad.duration().equals("-:--"));
        check("null and duplicate are rejected",
                !p.add(null) && !p.add(a) && p.getCount() == 2);
        check("bad index returns null", p.get(-1) == null && p.remove(2) == null);

        // Copy
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == a);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}