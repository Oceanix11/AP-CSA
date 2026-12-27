import java.util.Scanner;

public class Salmon 
{
    public static void main(String[] args) 
    {
        // Create Scanner object to accept user input
        Scanner input = new Scanner(System.in);
        
        // Prompt user for month and capture input
        System.out.println("Enter month of year as a number: ");
        int month = input.nextInt();
        
        // Months 1-7: Not spawning season
        if (month >= 1 && month <= 7 || month == 12) 
        {
            System.out.println("Not spawning season");
        } 
        // Months 8-11: Spawning season
        else if (month >= 8 && month <= 11) 
        {
            System.out.println("Spawning season");
        } 
        // Month 12: Not spawning season
        else 
        {
            System.out.println("Invalid month.");
        }
    }
}