import transaction.Deposit;
import transaction.Transfer;
import transaction.Withdraw;
import users.Login;
import users.Registration;

class Main{
    public static void main(String[] args){


        Registration registration = new Registration();
        Login login = new Login();

        System.out.println();

        login.login_reader();
        login.login_start();

        System.out.println();

        Withdraw.start();


    }
}