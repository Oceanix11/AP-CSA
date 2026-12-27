import java.util.Scanner;

public class PhotoWallPlanner
{
    public static void main(String[] args)
    {
        int wallHeight = 96;
        Scanner input = new Scanner(System.in);
        System.out.println("What is the height of each picture?");
        int pictureHeight = input.nextInt();
        double totalRows = (double)wallHeight/pictureHeight;
        int completeRows = (int)totalRows;
        int inchesLeftover = wallHeight % pictureHeight;
        System.out.println("Total rows (including partial rows): " + totalRows);
        System.out.println("Complete rows: " + completeRows);
        System.out.println("Inches leftover: " + inchesLeftover);
    }
}