package Model;

import java.util.ArrayList;

public class BankAccount {

    private ArrayList<BankAccount> client;
    private float balance;


    public float getBalance() {
        String formatted = String.format("%.2f", balance);
        return Float.parseFloat(formatted);
    }

    public BankAccount() {
        client = new ArrayList<>();
    }



    public void Deposit(float amount) {
        if (amount <= 0) {
            print("Invalid input. Please provide correct amount to be deposit");
        }

        String formatted = String.format("%.2f", amount);
        balance += Float.parseFloat(formatted);
        print("Deposit successful of amount R " + formatted);


    }


    public void withdraw(float amount) {

        if (this.getBalance() < amount) {
            print("Insufficient Funds.");
        }
        else {
            balance -= amount;
            print("Withdrew Amount of R " + amount + " successfully.");
        }
    }

    public void print(String message) {
        System.out.println(message);
    }
}
