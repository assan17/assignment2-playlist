public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist larin = new Artist("Larin", "rap", 2018);
        Artist hovanskiy = new Artist("Hovanskiy", "rock", 2009);
        Artist badArtist = new Artist("  ", null, 1500);
        System.out.println(larin);
        System.out.println(hovanskiy);
        System.out.println("Invalid artist: " + badArtist);

        System.out.println("\n=== Songs ===");
        Song s1 = new Song("Zvezda", larin, 185);
        Song s2 = new Song("Assanali", larin, 214);
        Song s3 = new Song("Planeta", hovanskiy, 247);
        Song s4 = new Song("Game", hovanskiy, 162);
        Song badSong = new Song(null, null, -5);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println("Invalid song: " + badSong);
        System.out.println("s1 and s2 have the same artist object: "
                + (s1.getArtist() == s2.getArtist()));

        System.out.println("\n=== Playlists ===");
        Playlist top = new Playlist("Top songs", 5);
        Playlist good = new Playlist("Good songs", 3);
        top.add(s1);
        top.add(s2);
        top.add(s3);
        good.add(s2);
        good.add(s4);

        top.playAll();
        top.playAll();
        good.playAll();
        s2.like();
        s2.like();
        s1.like();
        top.printReport();
        good.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays in Top songs: " + top.get(1).getPlays());
        System.out.println("Plays in Good songs: " + good.get(0).getPlays());
        System.out.println("Same object: " + (top.get(1) == good.get(0)));

        System.out.println("\n=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + top.mostPlayed());
        System.out.println("moveUp(2): " + top.moveUp(2));
        top.printReport();
        System.out.println("Removed: " + top.remove(0).getTitle());
        top.printReport();

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = top.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("top.get(0): " + top.get(0));
    }
}