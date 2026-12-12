package com.example.exampledemo.modal;

public class BankAccount {
    private int bankAccountNumber;
    private String name;
    private double balance;


    public void setBankAccountNumber(int bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setBalance(double balance) {
        this.balance = balance;
    }

public void display() {
    System.out.println("Account Number: " + bankAccountNumber);
    System.out.println("Name: " + name);
    System.out.println("Balance: " + balance);
}
}
