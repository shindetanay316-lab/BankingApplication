package com.bank;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(System.in);
    	Account acc = new Account();
    	Account bal = new Account();
    	Account wd = new Account();
    	Account dp = new Account();
    	boolean log = true;
    	
    	
    	int choice;
    	 while (log) {
             System.out.println("*=*=*=*=*= WELCOME to CSMSS BANK *=*=*=*=*=\n");
             System.out.println("1 - Create Account");
             System.out.println("2 - Log In ");
             System.out.println("3 - Exit");
             System.out.print("Enter the Choice : ");
             choice = sc.nextInt();
             System.out.println("**************************************************************");

             switch (choice) {
                 case 1:
                     System.out.println("Account Creation....");
                     System.out.print("Enter the Username : ");
                     String newUser = sc.next();
                     System.out.print("Enter the Password : ");
                     String newPass = sc.next();
                     acc.AccountCreation(newUser, newPass);
                     break;
                 case 2:
                	 System.out.println("Log in ....");
                	 System.out.print("Enter username: ");
                     String user = sc.next();
                     System.out.print("Enter password: ");
                     String pass = sc.next();
                     if(acc.Login(user, pass)) {
                    	 boolean process = true;
                         while (process) {
                             System.out.println("**************************************************************");
                             System.out.println("1 - Display Balance");
                             System.out.println("2 - Deposit");
                             System.out.println("3 - Withdraw");
                             System.out.println("4 - Delete Account");
                             System.out.println("5 - Logout");
                             System.out.print("Enter the Choice : ");
                             choice = sc.nextInt();
                             System.out.println("**************************************************************\n");

                             switch (choice) {
                                 case 1:
                                     bal.display(user);
                                     break;
                                 case 2:
                                	 System.out.print("Enter amount to be debited: ");
                                     double dep = sc.nextDouble();
                                     dp.credit(user,dep);
                                     break;
                                 case 3:
                                	 System.out.print("Enter amount to be debited: ");
                                     double wit = sc.nextDouble();
                                     wd.debit(user, wit);
                                     break;
                                 case 4:
                                	 acc.DeleteAccount(user);
                                     process = false;
                                     break;
                                 case 5:
                                	 process = false;
                                     System.out.println("You have succesffully logged out!!!");
                                	 break;
                                 default:
                                     System.out.println("Invalid input");
                                     break;
                             }
                         }
                     }
                     break;
                 case 3:
                     log = false;
                     break;
                 default:
                     System.out.println("Invalid input");
                     break;
             }
         }
    }
}
