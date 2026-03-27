
import java.util.ArrayList;

public class Logic {
    public static ArrayList<Cards> deck;
    public static int prog;
    public static ArrayList<Cards> board;


    public static void initialize(){
        deck = Stack.generateCards();
        board = new ArrayList<Cards>(); //put nine cards
        prog = 9;
        for (int i = 0; i < prog; i++){
            board.add(deck.get(i));
        }
    }


    public static void main(String[] args) { 
        initialize();
        ElevensGUIRunner game = new ElevensGUIRunner(board);

    }
    
}
