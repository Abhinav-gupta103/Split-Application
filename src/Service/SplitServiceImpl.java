package Service;

import java.time.Period;
import java.util.Arrays;
import java.util.HashMap;

import Service.Split.Equal;
import Service.Split.Exact;
import Service.Split.Percent;
import models.Transaction;
import models.User;

public class SplitServiceImpl implements SplitService {
    HashMap<Integer, User> users = new HashMap<>();

    public SplitServiceImpl(HashMap<Integer, User> users) {
        this.users = users;
    }

    @Override
    public void split(int user_id, int amount, int[] user_ids, String expenseType, double[] expense_share) {
        User spender = this.users.get(user_id);
        int lenders_count = user_ids.length;
        double split_amount = 0.00;

        switch (expenseType) {
            case "EQUAL":
                Equal equal = new Equal();
                split_amount = equal.split(amount, lenders_count);
                for (int i = 0; i < lenders_count; i++) {
                    Transaction transaction = new Transaction(i, split_amount, user_ids[i]);
                    this.users.get(user_ids[i]).addTransaction(transaction);
                }

                break;
            case "PERCENT":
                if (is_valid_percent(expense_share) == false) {
                    System.out.println("Invalid expense share");
                    return;
                }
                Percent percent = new Percent();
                for (int i = 0; i < lenders_count; i++) {
                    split_amount = percent.split(amount, expense_share[i]);
                    Transaction transaction = new Transaction(i, split_amount, user_ids[i]);
                    this.users.get(user_ids[i]).addTransaction(transaction);
                }
                break;
            case "EXACT":
                if (is_valid_exact(amount, expense_share) == false) {
                    System.out.println("Invalid expense share");
                    return;
                }
                for (int i = 0; i < lenders_count; i++) {
                    Transaction transaction = new Transaction(i, expense_share[i], user_ids[i]);
                    this.users.get(user_ids[i]).addTransaction(transaction);
                }
                break;

            default:
                System.out.println("Invalid Expense type");
                break;
        }
        
    }

    private boolean is_valid_exact(int amount, double[] expense_share) {
        double total = Arrays.stream(expense_share).sum();
        return total == amount;
    }

    private boolean is_valid_percent(double[] expense_share) {
        double total = Arrays.stream(expense_share).sum();
        return total == 100.00;
    }

    @Override
    public void show_all() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'show_all'");
    }

    @Override
    public void show_user(int user_id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'show_user'");
    }

}
