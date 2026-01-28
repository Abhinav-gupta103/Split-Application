import java.util.Scanner;

import Service.SplitService;
import Service.SplitServiceImpl;
import models.User;

import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        User u1 = new User(1, "Ram", "ram1@email.com", "123456789");
        User u2 = new User(2, "Shyam", "Shyam2@email.com", "234567891");
        User u3 = new User(3, "Laxman", "laxman3@email.com", "345678912");

        HashMap<Integer, User> users = new HashMap<>();
        users.put(u1.id, u1);
        users.put(u2.id, u2);
        users.put(u3.id, u3);
        Scanner sc = new Scanner(System.in);

        SplitService splitService = new SplitServiceImpl(users);

        while (true) {
            System.out.println("1. Expense");
            System.out.println("2. Show");
            System.out.println("3. Show user_id");

            int val = sc.nextInt();
            switch (val) {
                case 1:
                    System.out.println("Expense registration...");
                    System.out.println("UserId: ");
                    int userId = sc.nextInt();
                    int amount = sc.nextInt();
                    int no_of_users = sc.nextInt();
                    int[] user_ids = new int[no_of_users];
                    for (int i = 0; i < no_of_users; i++) {
                        user_ids[i] = sc.nextInt();
                    }

                    String expenseType = sc.nextLine();
                    expenseType = expenseType.toUpperCase();
                    double[] expense_share = new double[no_of_users];
                    if (expenseType != "EQUAL") {
                        for (int i = 0; i < no_of_users; i++) {
                            expense_share[i] = sc.nextInt();
                        }
                    }
                    splitService.split(userId, amount, user_ids, expenseType, expense_share);

                    break;
                case 2:
                    splitService.show_all();
                    break;
                case 3:
                    System.out.println("UserId: ");
                    int id = sc.nextInt();
                    splitService.show_user(id);
                    break;

                default:

                    System.out.println("Invalid input");
                    break;
            }
        }

    }
}
