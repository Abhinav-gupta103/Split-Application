package models;

public class Transaction {
    public int id;
    public double amount;
    public int userId;

    public Transaction(int id, double amount, int userId) {
        this.id = id;
        this.amount = amount;
        this.userId = userId;
    }

}
