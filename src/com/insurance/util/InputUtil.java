package com.insurance.util;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputUtil {
	public static String readString(
            Scanner scanner, String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }

    public static int readInt(
            Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Enter a valid integer.");
            }
        }
    }

    public static BigDecimal readBigDecimal(
            Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            try {

                return new BigDecimal(
                        scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid amount. Enter a valid number.");
            }
        }
    }

    public static String readPassword(
            Scanner scanner, String message) {

        System.out.print(message);

        return scanner.nextLine();
    }

}
