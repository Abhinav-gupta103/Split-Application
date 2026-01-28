package models;

import java.util.ArrayList;
import java.util.List;

public class User {
    public int id;
    public String name;
    public String email;
    public String mobile;
    // public double amount;
    public List<Transaction> transaction = new ArrayList<>();

    public User(int id, String name, String email, String mobile) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        // this.amount = 0.00;
    }

    public void addTransaction(Transaction transaction){
        this.transaction.add(transaction);

    }

}
