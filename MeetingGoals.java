import java.util.Scanner;

public class Goals
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your goal: ");
        int goal = input.nextInt();
        System.out.println("Enter your actual amount: ");
        int actual = input.nextInt();
        boolean wentOverGoal = actual > goal;
        boolean shortOfGoal = actual < goal;
        boolean metGoal = actual == goal;
        System.out.println("Went over goal? " + wentOverGoal);
        System.out.println("Fell short of goal? " + shortOfGoal);
        System.out.println("Met goal exactly? " + metGoal);
    }
}