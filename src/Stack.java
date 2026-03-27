
import java.util.ArrayList;

public class Stack {

    public static ArrayList<Cards> generateCards(){
        String[] suits = {"CLUBS", "DIAMONDS", "HEARTS", "SPADES"};
        ArrayList<Cards> deck = new ArrayList<Cards>();
        for(int i = 0; i < 4; i++){
            for(int j = 1; j < 14; j++){
                Cards card = new Cards(j, suits[i]); //generate arraylist of all card objects
                deck.add(card);
            }
        }
        shuffleCards(deck);//shuffles the card stack so its new
        return deck;
    }
    public static void shuffleCards(ArrayList<Cards> deck){ //swaps random cards
        for(int i = 0; i < deck.size(); i++){
            int random = (int)(Math.random() * deck.size());
            Cards temp = deck.get(i);
            deck.set(i, deck.get(random));
            deck.set(random, temp);
        }
    }
    
}
