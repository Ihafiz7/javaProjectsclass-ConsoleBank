package com.bank.consolebank.entity;

import java.io.Serializable;

public class Accounts implements Serializable{

    private Integer id;
    private String name;
    private Double balance;

    public Accounts(Integer id, String name, Double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Accounts: ");
        sb.append(" id= ").append(id);
        sb.append(", name= ").append(name);
        sb.append(", balance= ").append(balance);
        sb.append('}');
        return sb.toString();
    }

    public Boolean deposit(Double amu) {
        if (amu > 0) {
            balance += amu;
            System.out.println("Deposit Successful. New Balance: " + balance);
            return true;
        } else {
            System.out.println("Deposite failed");
            return false;
        }
    }

    public Boolean withdraw(Double amu) {
        if (amu <= balance) {
            balance -= amu;
            System.out.println("Withdraw Successfull.New Balance:  " + balance);
            return true;
        } else {
            System.out.println("Insufficiant ammount.");
            return false;
        }
    }
    public void display(){
        System.out.println("Account Id: " + id + ", Name: " + name+ ", Balance: " + balance);
    }

}
