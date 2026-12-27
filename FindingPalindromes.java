import java.util.Scanner;

public class Palindromes
{
    public static void main(String[] args)
    {
        String reverse = null;
        Scanner input = new Scanner(System.in);
        System.out.println("Type in your text: ");
        String text = input.nextLine();
        
        // Check if input is a palindrome, printing a response accordingly
        if (isPalindrome(text))
        {
            System.out.println("Your word is a palindrome!");
        }
        else
        {
            System.out.println("Not a palindrome :(");
        }
    }
    
    /**
     * This method reverses a String.
     * 
     * @param text The string to reverse.
     * @return The new reversed String.
     */
    public static String reverse(String text)
    {
        
        String reverse = "";
        for(int i = text.length() - 1;i >= 0; i-- ){
            reverse += text.charAt(i);
        }
        return reverse;
    }
    
    /**
     * This method determines if a String is a palindrome,
     * which means it is the same forwards and backwards.
     * 
     * @param text The text you want to check as a palindrome.
     * @return A boolean of whether or not it is a palindrome.
     */
    public static boolean isPalindrome(String text)
    {
        if (text.equals(reverse(text))){
            return true;
        }
        else{
            return false;
        }
        
    }
}