package com.bank.consolebank.service;

import com.bank.consolebank.entity.Accounts;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankSystem {

    private static Map<Integer, Accounts> accounts = new HashMap<>();
    private static final String FILE_NAME = "accounts.bat";

    private static void createAccount(Scanner sc) {
        System.out.println("Enter Your ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Innitial Balance: ");
        Double balance = sc.nextDouble();
        sc.nextLine();

        if (accounts.containsKey(id)) {
            System.out.println("Account Already Exists.");
        } else {
            accounts.put(id, new Accounts(id, name, balance));
            System.out.println("Account Created Successfully.");
        }
    }

    private static void depositeMoney(Scanner sc) {
        System.out.println("Enter Your Account Id: ");
        int id = sc.nextInt();

        System.out.println("Enter amount to deposite");
        Double amu = sc.nextDouble();

        Accounts acc = accounts.get(id);

        if (acc != null) {
            acc.deposit(amu);
        } else {
            System.out.println("No Such Account");
        }
    }

    private static void withdrawMoney(Scanner sc) {
        System.out.println("Enter Your Account Id: ");
        int id = sc.nextInt();

        System.out.println("Enter amount to withdraw");
        Double amu = sc.nextDouble();

        Accounts acc = accounts.get(id);

        if (acc != null) {
            acc.withdraw(amu);
        } else {
            System.out.println("No Account Information found");
        }
    }

    private static void displayBalance(Scanner sc) {

        System.out.println("Enter Your Account Id: ");
        int id = sc.nextInt();

        Accounts acc = accounts.get(id);

        if (acc != null) {
            acc.display();
        } else {
            System.out.println("No Account Information found");
        }
    }

    private static void saveAccounts() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            out.writeObject(accounts);
            System.out.println("Account Saved-----");
        } catch (IOException e) {
            System.out.println("Error Saving account. " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void loadAccounts() {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME));
            accounts = (Map<Integer, Accounts>) in.readObject();
            System.out.println("Reading From old data ------");
        } catch (FileNotFoundException e) {
            System.out.println("No Data Found ---------");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        loadAccounts();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Mini Bank Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account");
            System.out.println("5. Save & Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 ->
                    createAccount(sc);
                case 2 ->
                    depositeMoney(sc);
                case 3 ->
                    withdrawMoney(sc);
                case 4 ->
                    displayBalance(sc);
                case 5 ->
                    saveAccounts();
                default ->
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

}
