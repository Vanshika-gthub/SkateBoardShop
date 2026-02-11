public class Inventory
{
    // Create your instance variables
    private int numberOfDecks;

    // Create your constructor
    public Inventory(int decks){
        numberOfDecks = decks;
    }

    // Create your instance methods
    public int getNumberOfDecks(){
        return numberOfDecks;
    }

    public void addDecks(int decks){

        if (decks > 0){
            numberOfDecks += decks;
        }
    }

    public void removeDecks(int decks){

        if (decks > 0 && decks <= numberOfDecks){
            numberOfDecks -= decks;
        }
    }

    public String toString(){

        return ("Number of decks: " + numberOfDecks);
    }


}