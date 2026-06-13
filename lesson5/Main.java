package lesson5;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static BankAccount findAccount(
            List<BankAccount> accounts,
            String accountId) {

        for (BankAccount account : accounts) {
            if (account.getAccountId().equals(accountId)) {
                return account;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        List<BankAccount> accounts = new ArrayList<>();

        accounts.add(new BankAccount("ACC001", 1000000));
        accounts.add(new BankAccount("ACC002", 500000));
        accounts.add(new BankAccount("ACC003", 200000));

        try {
            BankAccount acc1 =
                    findAccount(accounts, "ACC001");

            acc1.deposit(300000);

            System.out.println(
                    "Gửi tiền thành công!");
            System.out.println(acc1);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            BankAccount acc2 =
                    findAccount(accounts, "ACC002");

            acc2.withdraw(200000);

            System.out.println(
                    "\nRút tiền thành công!");
            System.out.println(acc2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            BankAccount source =
                    findAccount(accounts, "ACC001");

            BankAccount target =
                    findAccount(accounts, "ACC003");

            source.transfer(target, 400000);

            System.out.println(
                    "\nChuyển tiền thành công!");

            System.out.println(source);
            System.out.println(target);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(
                "\n===== DANH SÁCH TÀI KHOẢN =====");

        for (BankAccount account : accounts) {
            System.out.println(account);
        }
    }
}