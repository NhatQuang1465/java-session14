package lesson3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankAccount {
    public static void main(String[] args) {
        double balance = 1_000_000;
        final double MIN_BALANCE = 50_000;

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập số tiền muốn rút: ");
            double amount = scanner.nextDouble();

            if (amount > balance) {
                throw new IllegalArgumentException(
                        "Lỗi: Số tiền rút vượt quá số dư!");
            }

            if (balance - amount < MIN_BALANCE) {
                throw new IllegalArgumentException(
                        "Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }

            balance -= amount;

            System.out.println("Rút tiền thành công!");
            System.out.println("Số tiền đã rút: " + amount + " đồng");
            System.out.println("Số dư còn lại: " + balance + " đồng");

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}