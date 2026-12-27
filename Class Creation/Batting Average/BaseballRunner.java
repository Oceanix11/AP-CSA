public class BaseballRunner
{
    public static void main(String[] args)
    {
        // Create object with new constructor
        BaseballPlayer player = new BaseballPlayer("Ken Griffey Jr.", 2781, 9801);

        // Print out player's batting average
        System.out.println(player.battingAverage());
    }
}