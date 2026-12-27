
import java.util.Scanner;

public class TaffyRunner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Starting Taffy Timer...");
        System.out.print("Enter the temperature: ");
        int temperature = input.nextInt();

        while (temperature < 270) {
            System.out.println();
            System.out.println("The mixture isn't ready yet.");
            System.out.print("Enter the temperature: ");
            temperature = input.nextInt();
        }

        System.out.println("Your taffy is ready for the next step!");

        
    }
}