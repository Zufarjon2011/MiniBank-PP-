package transaction;

import users.Login;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Withdraw {


    static String path = "D:\\Zufar's stuff\\MiniBank\\src\\cash";
    static double balance_after;
    static double user_cash;
    static double cash_amount;


    public static void start(){
        read();
        Scanner scanner = new Scanner(System.in);

        System.out.println("!BALANCE!");
        System.out.println(Login.getUser_balance());

        System.out.println("Enter Amount To Withdraw: ");
        double amount = scanner.nextDouble();

        if(amount > Login.getUser_balance() || amount < 0){
            System.out.println("INSUFFICIENT FUNDS, TRY WITHDRAWING REAL NUMBERS!");
        }else {
            balance_after = Login.getUser_balance() - amount;
            cash_amount = amount;
            user_cash += cash_amount;
            Login.balance.set(Login.index, balance_after);

            System.out.println("Balance Before--->" + Login.getUser_balance() + amount);
            System.out.println("Balance After--->" + balance_after);
            System.out.println(Login.balance.get(Login.index));

            Login.update();
            create();
        }
    }

    public static void create(){
        try(FileWriter writer = new FileWriter(path + "\\" + Login.getUser_id() + "_CASHM.txt")){
            writer.write(cash_amount + "");
        }catch (Exception e){
            System.out.println("ERROR WHILE CREATING A FILE!");
        }

    }

    //before running, important to get the USER_CASH
    public static void read(){
        try(BufferedReader reader = new BufferedReader(new FileReader(path + "\\" + Login.getUser_id() + "_CASHM.txt"))){
            String line;
            while ((line = reader.readLine()) != null){
                user_cash = Double.parseDouble(line);
            }
        }catch (Exception e){
            System.out.println("ERROR WHILE READING");
        }
    }

    public static void updatecash(){
        try(FileWriter writer = new FileWriter(path + "\\" + Login.getUser_id() + "_CASHM.txt")){
            writer.write(user_cash + "");
        }catch (Exception e){
            System.out.println("ERROR WHILE CREATING A FILE!");
        }
    }
}
