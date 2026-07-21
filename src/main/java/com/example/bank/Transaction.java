package com.example.bank;

public class Transaction {
    private int id;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String type; // "deposit", "withdraw", "transfer"
    private String date;

    public Transaction() {}

    public Transaction(String fromAccount, String toAccount, double amount, String type) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.type = type;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFromAccount() { return fromAccount; }
    public void setFromAccount(String fromAccount) { this.fromAccount = fromAccount; }

    public String getToAccount() { return toAccount; }
    public void setToAccount(String toAccount) { this.toAccount = toAccount; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return date + " - " + type + " - " + amount + " تومان" +
                (toAccount != null && !toAccount.isEmpty() ? " به حساب " + toAccount : "");
    }
}