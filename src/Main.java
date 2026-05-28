public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMO DEL DECK DE POKER ===\n");

        Deck deck = new Deck ();
        System.out.println("Deck inicializado con " + deck.size() + " cartas.\n");

        System.out.println("--- shuffle() ---");
        deck.shuffle();
        System.out.println();

        System.out.println("--- head() ---");
        deck.head();
        System.out.println();

        System.out.println("--- pick() ---");
        deck.pick();
        System.out.println();

        System.out.println("--- hands() ---");
        deck.hand();
    }
}
