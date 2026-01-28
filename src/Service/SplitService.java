package Service;

public interface SplitService {
    public void split(int user_id, int amount, int[] user_ids, String expenseType, double[] expense_share);

    public void show_all();

    public void show_user(int user_id);
}
