package transaction;

import users.Login;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Deposit {


    static String path = "D:\\Zufar's stuff\\MiniBank\\Bank_Money.txt";
    static ArrayList<Double>bank_money = new ArrayList<>();
    static double money_GOT;

    public static void run(){
        try(BufferedReader reader = new BufferedReader(new FileReader(path))){
            String line = reader.readLine();
            if(line != null){
                bank_money.add(Double.parseDouble(line.trim()));
            }
        }catch (Exception e){
            System.out.println("ERROR WHILE READING FILE!");
        }
    }
    public static void deposit(){
        money_GOT = bank_money.get(0);

        double User_balance = Login.getUser_balance();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Amount to Deposit: ");
        double amount = scanner.nextDouble();

        if(amount > bank_money.get(0) || amount < 0){
            System.out.println("Unable To Deposit Such Big Numbers!");
            System.out.println(bank_money.get(0));
        }else {
            money_GOT -= amount;
            bank_money.set(0, money_GOT);

            User_balance += amount;
            Login.balance.set(Login.index, User_balance);
            try(FileWriter writer = new FileWriter("D:\\Zufar's stuff\\MiniBank\\users_info_balance.txt")){
                for(double balances : Login.balance){
                    writer.write(balances + "\n");
                }
            }catch (Exception e){
                System.out.println("ERROR WHILE READING A FILE!");
            }
            try (FileWriter writer = new FileWriter(path)){
                for (double money_final : bank_money){
                    writer.write(money_final + "\n");
                }
            }catch (Exception e){
                System.out.println("ERROR WHILE READING A FILE!");
            }

            //history tracking
            History_tracker.deposit_track(Login.getUser_balance(), amount);
        }

    }
}
