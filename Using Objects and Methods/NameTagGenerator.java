import java.util.Scanner;

public class NameTagGenerator
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a name: ");
        name1 = input.nextLine();
        System.out.println("Enter a name: ");
        name2 = input.nextLine();
        displayNameTag(name1);
        displayNameTag(name2);
        
        
    }
    
    
    /* Takes in a person's name and then 
    * prints a nametag, which includes the following:
    * Name
    * Number of characters in the name
    * Last letter in the name
    */
    public static void displayNameTag(String name)
    {
        System.out.println("****************\n" + "Name: " + name + "\nLength: " + name.length + "characters\n" + "Last Letter: " + name.substring(name.length() - 1));
    }
}