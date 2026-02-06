package LAB2TASKS;

import java.util.Scanner;

public class TASK5BANK {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username2 = s.nextLine();
        String username1 = "Malaika Zaim";
        System.out.print("Enter password: ");
        String pw2 = s.nextLine();
        String pw1 = "020050";
        int choice;
        double current_balance = 50500.50; //new_balance = 50500.50 ;
        String con = "y";

        if ((!username1.equalsIgnoreCase(username2)) || (!pw1.equalsIgnoreCase(pw2))){
            System.out.println("Incorrect Username and/or Password. Login Failed");
            System.out.println("Now Exiting System...");
            return;

        }else{
            do{
                System.out.println("\t**Welcome to Bank of Pakistan**\n\tMain Menu");
                System.out.println("\t\t1. Deposit Money\n\t\t2. Withdraw Amount\n\t\t3. Account Status");
                System.out.print("\tSelect your Choice: ");
                choice = s.nextInt();

                switch (choice){
                    case 1:
                        System.out.print("Current Balance = " + current_balance + "\nEnter deposit amount: ");
                        double deposit = s.nextDouble();
                        current_balance += deposit;
                        //new_balance = current_balance + deposit;
                        System.out.println("Deposit Successful. \nUsername: " + username1 + "\tNew Balance = " + current_balance);
                        System.out.print("\nDo you want to continue. Enter Y(yes)/N(No) only: ");
                        con = s.next();
                        break;

                    case 2:
                        System.out.print("Current Balance = " + current_balance + "\nEnter withdrawal amount: ");
                        double withdraw = s.nextDouble();
                        //new_balance = current_balance - withdraw;
                        if (withdraw<=current_balance){
                            current_balance -= withdraw;
                            System.out.println("Withdrawal Successful.\nUsername: " + username1 + "\tRemaining Balance = " + current_balance);
                        }else{
                            System.out.println("Withdrawal Unsuccessful.\nUsername: " + username1 + "Current Balance = " + current_balance);
                        }
                        System.out.print("\nDo you want to continue. Enter Y(yes)/N(No) only: ");
                        con = s.next();
                        break;

                    case 3:
                        System.out.println("\tShowing Account Status...");
                        System.out.println("\t\tUsername: " + username1);
                        System.out.println("\t\tAccount Type: Current");
                        System.out.println("\t\tRemaining Balance: " + current_balance);
                        //System.out.println("\t\tAmount after Withdrawal/Deposit: " + new_balance);

                        System.out.print("\nDo you want to continue. Enter Y(yes)/N(No) only: ");
                        con = s.next();
                        break;
                }

            }while(con.equalsIgnoreCase("y"));
            System.out.println("Now Exiting System...");
            return;
        }

    }
}
