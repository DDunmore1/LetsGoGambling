import java.util.*;

public class Deck{
    private ArrayList<Card> deck = new ArrayList<>();
    private Deque<Card> stack = new ArrayDeque<>();
    private int size = 0;

    public Deck(){
        String[] suite = {"Heart", "Spade", "Club", "Diamond"};
        String[] name = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};


        for(String s : suite){
           for(int i = 0; i < name.length; i++){
               deck.add(new Card(s,name[i], i+1));
               this.size ++;
           }
        }
    }

    public Deque<Card> shuffle() {
        if (!isStackEmpty() || this.size > 0) {
            Collections.shuffle(deck);
            stack.clear();
            for (Card c : deck) {
                stack.push(c);
            }
        }
        return stack;
    }


    public boolean isDeckEmpty(){
        if(this.size == 0)
            return true;
        return false;
    }
    public boolean isStackEmpty(){
        return stack.isEmpty();
    }

    public Card draw(){
        if(stack.isEmpty()) {
            throw new IllegalStateException("Deck is Empty");
        }
        this.size --;
        return stack.pop();
    }


    @Override
    public String toString(){
        return "";
    }

}