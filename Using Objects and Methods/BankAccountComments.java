public class BankAccount 
{
    public static void main(String[] args) 
    {
        // Create an account with an initial balance of $100
        double myAccount = 100;

        // Display the initial account balance
        System.out.print("Current balance: $");
        System.out.println(myAccount);

        // Deposit $50 into the account
        myAccount = myAccount + 50;
        System.out.print("Current balance: $");
        System.out.println(myAccount);

        // Withdraw $30 from the account
        myAccount = myAccount - 30;
        System.out.print("Current balance: $");
        System.out.println(myAccount);

        // Withdraw $150 from the account
        myAccount = myAccount - 150; 
        System.out.print("Current balance: $");
        System.out.println(myAccount);
    }
}