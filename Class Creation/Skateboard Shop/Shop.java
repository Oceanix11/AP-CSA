public class Shop 
{
    private String name;
    private int totalDecksSold;

    public Shop(String shopName) 
    {
        name = shopName;
        totalDecksSold = 0;
    }

    public void sellDecks(Inventory inventory, int decksToSell) 
    {
        if (decksToSell <= 0) 
        {
            System.out.println("Number of decks to sell must be positive.");
        } 
        else if (!inventory.checkInventory(decksToSell)) 
        {
            System.out.println("There are not enough decks in inventory to sell that amount.");
        } 
        else 
        {
            inventory.removeDecks(decksToSell);
            totalDecksSold += decksToSell;
        }
    }

    public void restockInventory(Inventory inventory, int decksToAdd) 
    {
        if (decksToAdd > 0) 
        {
            inventory.addDecks(decksToAdd);
        }
    }

    public int getTotalDecksSold() 
    {
        return totalDecksSold;
    }

    public String toString() 
    {
        return name + " number of decks sold: " + totalDecksSold;
    }
}