public class NumberTriangle
{
    public static void main(String[] args)
    {
       makeNumberTriangle();
       
       
    }
    
    // Prints an upright triangle with the numbers 1-5
    public static void makeNumberTriangle()
    {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
        }
        System.out.println();
    }
    }
}