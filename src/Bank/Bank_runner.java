package Bank;

import transaction.Deposit;
import transaction.Transfer;
import transaction.Withdraw;
import users.Login;
import users.Registration;

import java.util.Scanner;


import java.util.Scanner;

public class Bank_runner {

    static Registration registration = new Registration();
    static Login login = new Login();
    static Scanner scanner = new Scanner(System.in);

    public static void run() {

        boolean running = true;

        while (running) {

            System.out.println("************************");
            System.out.println("   🏦 WELCOME TO JAVA BANK");
            System.out.println("************************");

            System.out.println("1. Registration");
            System.out.println("2. Log In");
            System.out.println("3. Exit");

            System.out.print("Choose an option: ");
            int user_option = scanner.nextInt();

            switch (user_option) {

                case 1 -> {
                    registration.register();
                    registration.register_run();
                }

                case 2 -> {
                    if (login.authenticate()) {
                        dashboard();
                    }
                }

                case 3 -> {
                    running = false;
                    System.out.println("Thank you for using JAVA BANK!");
                }

                default -> System.out.println("Invalid option!");
            }
        }
    }

    static void dashboard() {

        boolean logged_in = true;

        while (logged_in) {

            System.out.println("\n************************");
            System.out.println("      BANK DASHBOARD");
            System.out.println("************************");

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Log Out");

            System.out.print("Choose an operation: ");
            int option = scanner.nextInt();

            switch (option) {

                case 1 -> {
                    Deposit.run();
                    Deposit.deposit();
                }

                case 2 -> {
                    Withdraw.start();
                }

                case 3 -> {
                    Transfer.start();
                }

                case 4 -> logged_in = false;

                default -> System.out.println("Invalid option!");
            }
        }
    }
}

