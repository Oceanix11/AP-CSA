public class TipCalculator
{
    public static void main(String[] args)
    {
        double meal = 25.99;
        double appetizer = 6.50;
        double drink = 3.99;
        
        // Create variables to store the different tip options
        double tipFifteen = 0.15;
        double tipTwenty = 0.2;
        double tipTwentyFive = 0.25;
        double total = meal + appetizer + drink;
        
        // Print out the total and different amounts for each tip option
        System.out.println("Total cost of the meal: ");
        System.out.println(meal+appetizer+drink);
        System.out.print("15% tip amount: ");
        System.out.println(tipFifteen*total);
        System.out.print("20% tip amount: ");
        System.out.println(tipTwenty*total);
        System.out.print("25% tip amount: ");
        System.out.println(tipTwentyFive*total);
        
    }
}