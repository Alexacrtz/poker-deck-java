import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Deck {
    private LinkedList<Card> cards;
    private ArrayList<Card> discardPile;

    private static final String[] PALOS = {"Treboles", "Corazones", "Picas", "Diamantes"};
    private static final String[] VALORES = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

    public Deck() {
        cards       = new LinkedList<>();
        discardPile = new ArrayList<>();
        inicializar();
    }

    private void inicializar() {
        cards.clear();
        discardPile.clear();
        for (String palo : PALOS) {
            String color = (palo.equals("Treboles") || palo.equals("Picas")) ? "Negro" : "Rojo";
            for (String valor : VALORES) {
                cards.add(new Card(palo, color, valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck.");
    }

    public Card head() {
        if (cards.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        Card card = cards.removeFirst();
        discardPile.add(card);
        System.out.println(card);
        System.out.println("Quedan " + cards.size());
        return card;
    }

    public Card pick() {
        if (cards.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        int index = new Random().nextInt(cards.size());
        Card card = cards.remove(index);
        discardPile.add(card);
        System.out.println(card);
        System.out.println("Quedan " + cards.size());
        return card;
    }

    public List<Card> hand() {
        List<Card> hand = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            if (cards.isEmpty()) break;
            Card card = cards.removeFirst();
            discardPile.add(card);
            hand.add(card);
            System.out.println(card);
        }
        System.out.println("Quedan " + cards.size());
        return hand;
    }

    public int size() { return cards.size(); }
}