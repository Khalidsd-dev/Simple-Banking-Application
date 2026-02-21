import Controller.BankAccountManager;
import Model.BankAccount;

import java.util.Scanner;

public class Main {
    private static String[] functions = {"Login", "Exit"};
    private static Scanner scanner = new Scanner(System.in);;
    public static String userName;
    public static String password;

    // Instantiate Bank Manager object
    public static BankAccount Manager = new BankAccount();

    public static void main(String[] args) {

        boolean Running = true;


        while(Running) {

            options();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear Buffer

            switch (choice) {
                case 1:
                    login();
                    break;

                case 2:
                    System.exit(0);
                    scanner.close();
                    break;

                default:
                    System.out.println("Invalid choice, Try Again!");
                    break;
            }


        }
    }


    private static boolean isString(String string){
        if (string.equals("") || string.isBlank()){
            return false;
        }

        return true;
    }

    // Iterate through list to display options in a nice format
    private static void options() {
        System.out.println("\n****** Welcome to BlueSeal Bank's lightweight banking interface: ************\n");
        for (int i = 0, count = 1; i < functions.length; i++, count++) {
            System.out.println(count + ". " + functions[i]);
        }

        System.out.print("\nEnter Option: ");

    }

    // Dynamic Prompt for reusability
    public static void prompt(String title) {
        System.out.print(title + ": ");
    }


    // Validate credentials from user by checking if they match stored credentials
    private static boolean validateCredentials(String username, String password) {
        final String u_Name = "admin579";
        final String u_Pass = "password";

        if ( !(username.equals(u_Name) && password.equals(u_Pass))) {
            System.out.println("Login credentials inccrrect!");
            return false;
        }

            System.out.println("\n Login SuccessFull..\n Welcome " + username); // Successful login
        return true;
    }


    /************ BANK UI ***********
     *
     */

    // ***** Login UI *****
    private static void login() {


        System.out.println("\n\nLogin to the to BlueSeal Bank with default credentials provided below: \nUserName: admin579\nPassword: password");

        while(true) {


            do {
                prompt("Username");
                userName = scanner.nextLine();

                if (!isString(userName)){
                    System.out.println("Please provide a valid Username.");
                }


            }
            while(!isString(userName));

            do {

                prompt("Password");
                password = scanner.nextLine();

                if (!isString(password)) {
                    System.out.println("Please provide a valid Password");
                }
            }
            while(!isString(password));


            if (validateCredentials(userName, password)){
                break;
            }
        }

        // When User logs in we Redirect them to Bank home Page
        Home();

    }

    private static void Home() {
        String[] availableBankOperations =  {"Deposit Money", "Withdraw Money", "Check Balance", "Exit"};


        while(true) {
            print("\n\n***** BlueSeal Bank *********\n \t");

            for (int i = 0, count = 1; i < availableBankOperations.length; i++, count++) {
                print(count + ". " + availableBankOperations[i]);
            }

            switch (Integer.parseInt(input())) {
                case 1:
                    print("Provide Amount of Money to be Deposited");
                    prompt("Deposit Amount:");
                    Manager.Deposit(Float.parseFloat(input()));


                    break;

                case 2:
                    print("****Withdraw Money****\n");
                    prompt("Amount: ");
                    Manager.withdraw(Float.parseFloat(input()));
                    break;

                case 3:
                    print("****Check Balance***\n");
                    print("Available Balance: R" + Manager.getBalance());
                    break;
                case 4:
                    scanner.close();
                    System.exit(0);

                default:
                    print("Invalid Input.");
                    break;
            }
        }


    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static String input() {
        String temp = scanner.nextLine();
        return temp;
    }

}