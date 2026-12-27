public class PointRunner 
{
    public static void main(String[] args) 
    {
        Point point1 = new Point(5, 10);
        System.out.println("Initial Point:");
        System.out.println(point1);

        PointUtility.movePoint(point1, 3, 4);
        System.out.println("After moving:");
        System.out.println(point1);

        PointUtility.resetPoint(point1);
        System.out.println("After resetting:");
        System.out.println(point1);
    }
}