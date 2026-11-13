import java.util.Scanner;

public class Main{

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // Banking system

        // declare variables

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            //display menu
            System.out.println("-----------------------");
            System.out.println("Banking System By Omar");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("-----------------------");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch(choice){
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice");
            }
            System.out.println("Thank you! have a nice day!");


        }
        scanner.close();




    }
    static void showBalance(double balance){
        System.out.printf("Your balance: $%f\n", balance);
    }
    static double deposit(){
        double amount;
        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Amount cant be negative");
        }
        else{
            return amount;
        }


        return 0;
    }
    static double withdraw(double balance) {
        double amount;
        System.out.println("Enter money to withdraw: ");
        amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.print("Not enough money");
            return 0;
        }
        else if(amount < 0){
            System.out.println("amount cant be negative");
            return 0;
        }
        else{
            return amount;
        }
    }
}

