public class SimpleGreeter 
{
    public static void main(String[] args) 
    {
        // Create people
        String person1 = "Maria";
        String person2 = "Julian";

        // Greet first person
        greetEnglish(person1);

        // Introduce two people
        introduce(person1, person2);
    }

    /**
     * Greets a person in English by printing "Hello" followed by their name.
     * Precondition: name should contain the name of a person.
     * Postcondition: A greeting is printed to the console.
     * @param name the name of the person being greeted
     */
    public static void greetEnglish(String name) 
    {
        System.out.print("Hello ");
        System.out.println(name);
    }

    /**
     * Introduces two people by printing the first person's name followed by
     * a message introducing them to the second person.
     * Precondition: name1 and name2 should contain the names of people.
     * Postcondition: An introduction is printed to the console.
     * @param name1 the name of the first person
     * @param name2 the name of the second person
     */
    public static void introduce(String name1, String name2) 
    {
        System.out.print(name1);
        System.out.print(", meet ");
        System.out.println(name2);
    }
}