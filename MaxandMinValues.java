import java.util.Scanner;

public class MaxMin
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int largest = 0;
        int smallest = 0;
        System.out.println("Enter a number or 0 to quit: ");
        int num = input.nextInt();
        while(num != 0){
            System.out.println("Results so far: ");
            if (largest == 0 || num >= largest){
                largest = num;
            }
            if (smallest == 0 || num<= smallest){
                smallest = num;
            }
            System.out.println("Largest number: " + largest);
            System.out.println("Smallest number: " + smallest);
            System.out.println("Enter a number or 0 to quit: ");
            num = input.nextInt();
        }
        
        
    }
}