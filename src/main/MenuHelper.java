package main;

import java.util.Scanner;

public class MenuHelper {

    private Scanner keyboardInput;

    public MenuHelper(Scanner keyboardInput) {
        this.keyboardInput = keyboardInput;
    }

    public int getUserSelection(int max) {
        int selection = -1;
        while (selection < 1 || selection > max) {
            System.out.print("Please make a selection: ");
            if (keyboardInput.hasNextInt()) {
                selection = keyboardInput.nextInt();
            } else {
                keyboardInput.next();
            }
        }
        return selection;
    }

    public double readAmount(String prompt) {
        double amount = -1;
        while (amount <= 0) {
            System.out.print(prompt);
            if (keyboardInput.hasNextDouble()) {
                amount = keyboardInput.nextDouble();
            } else {
                keyboardInput.next();
            }
        }
        return amount;
    }

    public String readWord(String prompt) {
        System.out.print(prompt);
        return keyboardInput.next();
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        keyboardInput.nextLine();
        return keyboardInput.nextLine().trim();
    }

    public void viewBalances(Customer owner) {
        for (int i = 0; i < owner.getNumberOfAccounts(); i++) {
            BankAccount account = owner.getAccount(i);
            String label = "Account " + (i + 1);
            if (!account.getName().isEmpty()) {
                label = label + " (" + account.getName() + ")";
            }
            if (account.getIsClosed()) {
                System.out.println(label + ": closed");
            } else {
                System.out.println(label + ": $" + account.getBalance());
            }
        }
    }
}
