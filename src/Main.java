import transaction.Deposit;
import transaction.Transfer;
import users.Login;
import users.Registration;

class Main{
    public static void main(String[] args){


        Registration registration = new Registration();
        Login login = new Login();

//        registration.register();
//        registration.register_run();

        System.out.println();

        login.login_reader();
        login.login_start();

        System.out.println();

        Deposit.run();
        Deposit.deposit();

        System.out.println();

        Transfer.start();
    }
}