package transaction;

import users.Login;

import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class History_tracker {

    static String path = "D:\\Zufar's stuff\\MiniBank\\src\\history\\History.txt";
    static ArrayList<String> history = new ArrayList<>();

    public static void deposit_track(double User_balance, double deposit_amount){
        String info;
        info = "DEPOSIT\n" +
                Login.getUser_id() + "----->" + (User_balance - deposit_amount) +
                "------->" + deposit_amount + "\n";
        history.add(info);
        create_history();
    }
    public static void withdraw_track(double User_balance, double withdraw_amount){
        String info;
        info = "WITHDRAW\n" +
                Login.getUser_id() + "----->" + (User_balance + withdraw_amount) + "----->" +
                withdraw_amount + "\n";
        history.add(info);
        create_history();
    }
    public static void transfer_track(double User_balance, double transfer_amount, String to_user_id){
        String info;
        info = "TRANSFER\n" +
                Login.getUser_id() + "-------->" + (User_balance - transfer_amount) + "----->" +
                transfer_amount + "------>" + to_user_id + "\n";
        history.add(info);
        create_history();
    }

    public static void create_history(){
        try(FileWriter writer = new FileWriter(path, true)){
            for(String each : history){
                writer.write(each + "\n");
            }
        }catch (Exception e){
            System.out.println("ERROR WHILE CREATING A FILE!");
        }
    }
}
