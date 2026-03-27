import java.util.ArrayList;

public class Cards { 

    private int rank; 
    //A 2 3 4 5 6 7 8 9 10 J Q K 
    // is equivalent to
    //1 2 3 4 5 6 7 8 9 10 11 12 13
    private String suit; 
    

    public Cards(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }
    public int getRank() {
        return rank;
    }
    public String getSuit(){
        return suit;
    }
    public String toString(){

        return suit + "_" + rank;
    }
    public String getImageFile(){
        return toString() + ".png";

    }

    public static boolean match(ArrayList<Cards> chosen){ //true when match = 11. false when not
        
        if (chosen.size() == 3){
            //if this is jqk
            if (chosen.get(0).getRank() + chosen.get(1).getRank() + chosen.get(2).getRank() == 13+12+11){
                return true;
            }  
        }
        int sum = 0;
        for (Cards c : chosen){
            if (c.getRank() > 10){ //if not jqk, can not include jqk
                return false;
            }
            sum += c.getRank(); //add in the values
        }
        return sum ==11;
    }
}