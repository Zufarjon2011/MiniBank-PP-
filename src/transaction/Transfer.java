package transaction;

import users.Login;

import java.util.Scanner;

public class Transfer {
    static public void start(){

        Scanner scanner = new Scanner(System.in);

        double User_balance = Login.getUser_balance();

        System.out.print("Enter ID of Receiver: ");
        String to_id = scanner.nextLine();
        int receiverIndex = find(to_id) / 2;

        System.out.print("Enter Amount to Transfer: ");
        double amount = scanner.nextDouble();

        if(amount > User_balance || amount < 0){
            System.out.println("INSUFFICIENT FUNDS!");
        }else {
            User_balance -= amount;
            double balance = Login.balance.get(receiverIndex);

            Login.balance.set(Login.index, User_balance);
            Login.balance.set(receiverIndex, balance + amount);
            Login.update();

            History_tracker.transfer_track(Login.getUser_balance(), amount, to_id);
        }





    }

    static int find(String id){
        String target = id;
        int index = 0;

        for(int i = 0; i < Login.login_pass.size(); i++){
            if(Login.login_pass.get(i).equals(target)){
                index = i;
                break;
            }
        }
        return index;
    }
}
