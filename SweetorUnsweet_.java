import java.util.Scanner;

public class DrinkOrder
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("What do you want to drink?");
        String drink = input.nextLine();
        System.out.println("How many teaspoons of sugar do you want?");
        int teaspoons = input.nextInt();
        if (teaspoons > 0)
            System.out.println("Great! Here's one " + drink + " with sugar.");
        else
            System.out.println("Great! Here's one " + drink + " without sugar.");
        // Implement your program here
        
        // You may find it helpful to list the steps you
        // need to take as comments first, then write the code
    }
}