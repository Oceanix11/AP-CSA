
import java.util.Scanner;

public class GuessEverestHeight
{
    static final int EVEREST_HEIGHT = 8848;

    public static void main(String[] args)
    {
        System.out.println("Do you know how tall Mt. Everest is?");
        System.out.println("See if you can guess the height in meters.\n");

        guessTheHeight();
    }

    public static void guessTheHeight()
    {
        Scanner input = new Scanner(System.in);
        int guess = 0;

        while (guess != EVEREST_HEIGHT)
        {
            System.out.println("Guess the height: ");
            guess = input.nextInt();

            if (guess != EVEREST_HEIGHT)
            {
                System.out.println("That's not it!\n");
            }
            else
            {
                System.out.println("Right! Mt. Everest is 8,848 meters tall!");
            }
        }
    }
}