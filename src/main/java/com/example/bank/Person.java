package com.example.bank;

import java.util.Random;

public class Person {
    private String firstname;
    private String lastname;
    private String id;
    private String phonenumber;
    private String password;
    private double initialAmount;
    private String accountNumber;

    public Person() {}

    public Person(String firstname, String lastname, String id, String phonenumber,
                  String password, double initialAmount, String accountNumber) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.id = id;
        this.phonenumber = phonenumber;
        this.password = password;
        this.initialAmount = initialAmount;
        this.accountNumber = accountNumber;
    }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPhonenumber() { return phonenumber; }
    public void setPhonenumber(String phonenumber) { this.phonenumber = phonenumber; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getInitialAmount() { return initialAmount; }
    public void setInitialAmount(double initialAmount) { this.initialAmount = initialAmount; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public static String generateAccountNumber() {
        Random rnd = new Random();
        int num = rnd.nextInt(10000);
        return "IR" + System.currentTimeMillis() + String.format("%04d", num);
    }
}