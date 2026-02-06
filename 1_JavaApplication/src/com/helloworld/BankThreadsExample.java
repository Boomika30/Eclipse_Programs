package com.helloworld;

import java.util.Scanner;

public class BankThreadsExample {
	static Scanner scanner = new Scanner(System.in);
	static double balance;
	Thread depositTask;
	
	static {
		System.out.println("**********************WELCOME TO OUR BANK*************************");
		balance = 5000;
	}
	
	public static void main(String[] args) {
		int option;
		
		do {
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("-----------------------------------------------------------------------------");
			System.out.println("Hi!, What funtion do you want to perform?");
			System.out.println("1.Deposit \n2.Withdraw \n3.Check Balance \n4.Exit \n");
			option = scanner.nextInt();
			scanner.nextLine();
			
			switch(option) {
			case 1:
				Thread depositTask = new Thread(new Runnable() {
					 
					@Override
					public void run() {
						amountDeposit();
					}
				}, "DepositThread");
				
				depositTask.start();
				
				try {
					depositTask.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				break;
				
			case 2:
				Thread withdrawnTask = new Thread(new Runnable() {
					
					@Override
					public void run() {
						amountWithdraw();
					}
				}, "WithdrawThread");
				
				withdrawnTask.start();
				
				try {
					withdrawnTask.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				break;
				
			case 3:
				Thread balanceTask = new Thread(new Runnable() {
					
					@Override
					public void run() {
						checkBankBalance();
					}
				}, "BalanceThread");
				
				balanceTask.start();

				try {
					balanceTask.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				break;
				
			case 4:
				Thread exitTask = new Thread(new Runnable() {
					
					@Override
					public void run() {
						exit();
					}
				}, "ExitThread");
				
				exitTask.start();
				
				try {
					exitTask.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				break;
				
			default:
				System.out.println("OOPS!!! Something went wrong.....");
				break;
			}
			
			
		}while(option != 4);
		
	}
	
	private static  double amountDeposit() {
		System.out.println("*********DEPOSIT**********");
		System.out.println("Enter Account Holder Name: ");
		String holder_name1 = scanner.next();
		scanner.nextLine();
		System.out.println("Enter Account Number: ");
		Long account_number1 = scanner.nextLong();
		scanner.nextLine();
		System.out.println("Enter Amount to deposit: ");
		double amount1 = scanner.nextDouble();
		scanner.nextLine();
		balance = balance + amount1;
		System.out.println("-----------------------------------------------------------------------");
		System.out.println("__________________DETAILS OF TRANSACTION___________________");
		System.out.println("ACCOUNT HOLDER NAME: " + holder_name1 + "\n" + "ACCOUNT NUMBER: " + account_number1 + "\n" + "DEPOSIT AMOUNT: " + amount1 + "\n");
		System.out.println("***********AMOUNT " + amount1 + " SUCCESSFULLY DEPOSITED***********");
		System.out.println("-----------------------------------------------------------------------");
		return balance;
	}

	private static  void checkBankBalance() {
		if(balance <= 10) {
			System.out.println("OOPS!! You have only : " + balance);
		}else if (balance == 0) {
			System.out.println("You have Zero balance :(");
		}else {
			System.out.println("Balance Amount you have: " + balance);
		}
	}

	private static  double amountWithdraw() {
		System.out.println("*********WITHDRAW**********");
		System.out.println("Enter Account Holder Name: ");
		String holder_name = scanner.next();
		scanner.nextLine();
		System.out.println("Enter Account Number: ");
		Long account_number = scanner.nextLong();
		scanner.nextLine();
		System.out.println("Enter Amount to withdraw: ");
		double amount = scanner.nextDouble();
		scanner.nextLine();
		if(balance >= amount) {
			balance = balance - amount;
			System.out.println("-----------------------------------------------------------------------");
			System.out.println("__________________DETAILS OF TRANSACTION___________________");
			System.out.println("ACCOUNT HOLDER NAME: " + holder_name + "\n" + "ACCOUNT NUMBER: " + account_number + "\n" + "WITHDREW AMOUNT: " + amount + "\n");
			System.out.println("***********AMOUNT " + amount + " SUCCESSFULLY WITHDREW***********");
			System.out.println("-----------------------------------------------------------------------");
		}else {
			System.out.println("OOPS!! You have Insufficient Balance :(");
		}
		return balance;
	}

	private static  void exit() {
		System.out.println("****************Thank You for choosing Us...***********************");
		System.out.println("*********************Have a nice day**************************");
	}
}
