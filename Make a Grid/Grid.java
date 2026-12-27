public class Grid 
{
    private int size;
    
    public Grid(int gridSize)
    {
        size = gridSize;
    }
    
    // Prints a grid of size `size`
    public void printGrid()
    {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
            System.out.print("(" + row + "," + col + ") ");
        }
            System.out.println();
    }
        
        
    }
    
    public String toString()
    {
        return "Grid with a size of " + size;
    }
}