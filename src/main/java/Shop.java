public class Shop
{
    //Variables
    private String name;
    private int totalDecksSold;

    // Constructor
    public Shop(String n){
        name = n;
    }

    // Create your instance methods
    public void sellDecks(Inventory inv, int decks){

        if (decks <= 0){
            System.out.println("Cannot sell a non-positive amount. ");
        }

        else if (decks > inv.getNumberOfDecks()){
            System.out.println("Ther are not enough decks in the inventory.");
        }

        else{
            inv.removeDecks(decks);
            totalDecksSold += decks;
        }
    }

    public void restockInventory(Inventory inv, int decks){

        if (decks > 0){
            inv.addDecks(decks);
        }

        else{
            System.out.println("Cannot restock a non-positive number.");
        }
    }

    public int getTotalDecksSold(){
        return totalDecksSold;
    }

    public String toString(){
        return name + " number of decks sold " + totalDecksSold;
    }

}