public class MultiplicationTable 
{
    public static void main(String[] args) 
    {
        printTable(6);
        
        
        
    }

    // Prints the multiplication table (1-12) for the specified number
    public static void printTable(int num)
    {
        for (int i = 1; i < 13; i++){
            System.out.println("" + num + " * " + i + " = " + num*i);
        }
        
        
        
        
    }
}