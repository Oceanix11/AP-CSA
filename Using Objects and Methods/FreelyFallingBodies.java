public class FallingBodies
{
    public static void main(String[] args)
    {
        // Start here!
        final double g = 9.8;
        int t = 23;
        double h = 0.5 * g * t * t;
        double v = g * t;
        System.out.print("The height of the cliff is ");
        System.out.println(h);
        System.out.print("The final velocity of the ball is ");
        System.out.print(v);
    }
}