public class Inventory 
{
    private int numberOfDecks;

    public Inventory(int initialDecks) 
    {
        numberOfDecks = initialDecks;
    }

    public int getNumberOfDecks() 
    {
        return numberOfDecks;
    }

    public void addDecks(int decksToAdd) 
    {
        if (decksToAdd > 0) 
        {
            numberOfDecks += decksToAdd;
        }
    }

    public void removeDecks(int decksToRemove) 
    {
        if (decksToRemove > 0 && checkInventory(decksToRemove)) 
        {
            numberOfDecks -= decksToRemove;
        }
    }

    public boolean checkInventory(int decksToRemove) 
    {
        return decksToRemove <= numberOfDecks;
    }

    public String toString() 
    {
        return "Number of decks: " + numberOfDecks;
    }
}