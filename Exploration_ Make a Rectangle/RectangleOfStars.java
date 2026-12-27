public class RectangleOfStars
{
    public static void main(String[] args)
    {  
       // Call makeARectangle to produce a rectangle of stars *
       makeARectangle(4,5);
    }
       
    //Makes a rectangle of stars
    public static void makeARectangle(int rows, int cols)
    {
        // the outer loop represents the total number of rows
       for (int row = 0; row < rows; row++)
       {
           // the inner loop represents the total number of columns per row
           for (int col = 0; col < cols; col++)
           {
               System.out.print("* ");
           }
           System.out.println();
       }
    }
}