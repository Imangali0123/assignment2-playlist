public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2010);

        Song mine = new Song("Imangali's Song", aru, 185);
        Song lights = new Song("City Lights", aru, 210);
        Song wind = new Song("Wind", steppe, 242);
        Song river = new Song("River", steppe, 199);

        System.out.println("=== Invalid input ===");
        System.out.println(new Artist("  ", null, 1500));
        System.out.println(new Song(null, null, -5));

        Playlist morning = new Playlist("Morning", 10);
        morning.add(mine);
        morning.add(lights);
        morning.add(wind);

        Playlist road = new Playlist("Road trip", 5);
        road.add(river);
        road.add(mine); // the same object as in "Morning"

        morning.playAll();
        morning.playAll();
        road.playAll();
        mine.like();
        mine.like();
        wind.like();

        System.out.println("\n=== Reports ===");
        morning.printReport();
        road.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays seen from Morning: " + morning.get(0).getPlays());
        System.out.println("Plays seen from Road trip: " + road.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == road.get(1)));

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(2): " + morning.moveUp(2));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();
        System.out.println("Most played: " + morning.mostPlayed());

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("playlist.get(0): " + morning.get(0));
    }
}
