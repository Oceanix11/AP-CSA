public class HiddenMessage
{
    public static void main(String[] args)
    {
        String quote1 = "Coding like poetry";
        String quote2 = "should be short";
        String quote3 = "and concise.";
        String author = "Santosh Kalwar";
        
        //Write your code here!
        String al = author.substring(9, 11);
        String an = quote3.substring(0, 2);
        String space = quote1.substring(6,7);
        String t = author.substring(3,4);
        String u = quote2.substring(3,4);
        String r = author.substring(13);
        String ing = quote1.substring(3,6);
        System.out.println(al + an + space + t + u + r + ing);
    }
}