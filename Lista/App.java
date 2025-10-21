public class App {
    public static void main(String[] args) throws Exception {
        Listareproduccion lista = new Listareproduccion();

        lista.addSong("En Paris", 198);
        lista.addSong("Mente Positiva", 230);

        lista.printPlaylist();
    }
}
