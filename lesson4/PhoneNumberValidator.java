package lesson4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException(
                    "Sai độ dài (phải gồm đúng 10 chữ số)");
        }

        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberLengthException(
                    "Chứa ký tự không hợp lệ");
        }
    }
}

public class PhoneNumberValidator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<String> validPhones = new ArrayList<>();
        List<String> invalidPhones = new ArrayList<>();

        System.out.print("Nhập các số điện thoại (cách nhau bởi dấu phẩy): ");
        String input = scanner.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {
            phone = phone.trim();

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhones.add(phone + " -> " + e.getMessage());
            }
        }

        System.out.println("\n===== DANH SÁCH HỢP LỆ =====");
        if (validPhones.isEmpty()) {
            System.out.println("Không có số điện thoại hợp lệ.");
        } else {
            validPhones.forEach(System.out::println);
        }

        System.out.println("\n===== DANH SÁCH KHÔNG HỢP LỆ =====");
        if (invalidPhones.isEmpty()) {
            System.out.println("Không có số điện thoại không hợp lệ.");
        } else {
            invalidPhones.forEach(System.out::println);
        }

        scanner.close();
    }
}
