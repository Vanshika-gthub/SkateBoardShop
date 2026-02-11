public class SkateboardShopRunner
{
    public static void main(String[] args)
    {
        Inventory inv = new Inventory(50);
        Shop shop = new Shop("Hakuna Matata");

        System.out.println("-- Initial State --");
        System.out.println(inv);
        System.out.println(shop);
        System.out.println();

        System.out.println("-- Sells 30 decks --");
        shop.sellDecks(inv, 30);
        inv.removeDecks(30);
        System.out.println(inv);
        System.out.println(shop);
        System.out.println();

        System.out.println("-- Sells 50 decks --");
        shop.sellDecks(inv, 50);
        inv.removeDecks(50);
        System.out.println(inv);
        System.out.println(shop);
        System.out.println();

        System.out.println("-- Restock 100 decks --");
        shop.restockInventory(inv, 100);
        inv.addDecks(100);
        System.out.println(inv);
        System.out.println(shop);




    }
}