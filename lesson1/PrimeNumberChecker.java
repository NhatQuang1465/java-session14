package lesson1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PrimeNumberChecker {

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập một số nguyên: ");
            int number = scanner.nextInt();

            if (number <= 0) {
                throw new IllegalArgumentException("Số phải lớn hơn 0 để kiểm tra số nguyên tố.");
            }

            if (isPrime(number)) {
                System.out.println(number + " là số nguyên tố.");
            } else {
                System.out.println(number + " không phải là số nguyên tố.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số nguyên hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}