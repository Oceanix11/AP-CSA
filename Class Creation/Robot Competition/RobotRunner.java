public class RobotRunner
{
    public static void main(String[] args)
    {
        /* 
            NOTE: Do not change this tester code in order to 
            pass the activity's test cases
        */
        
        // Create a starter kit shared as a template
        Kit starterKit = new Kit("Basic Sensor", "Standard Gripper");

        // Create two robots using the same starter kit
        Robot nova = new Robot("Nova", 1, starterKit);
        Robot echo = new Robot("Echo", 1, starterKit);

        // Print the starting states
        System.out.println("-- Starter Kit --\n" + starterKit);
        System.out.println("\n" + nova);
        System.out.println("\n" + echo);

        // Nova is upgraded with a better sensor
        nova.upgradeSensor("Thermal Sensor");

        // Print the states again to see what changed
        System.out.println("\n-- Starter Kit --\n" + starterKit);
        System.out.println("\n" + nova);
        System.out.println("\n" + echo);
    }
}