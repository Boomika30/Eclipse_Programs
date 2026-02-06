package com.helloworld;

import java.util.Scanner;

public class Bank {
	// static variable shared across all objects of this class
	static Scanner scanner = new Scanner(System.in);
	static double balance;
	
	static {
		System.out.println("**********************WELCOME TO OUR BANK*************************");
		balance = 5000;
	}
	
	public static void main(String[] args) {
		int option;
		
		do {
			System.out.println("-----------------------------------------------------------------------------");
			System.out.println("Hi!, What funtion do you want to perform?");
			System.out.println("1.Deposit \n2.Withdraw \n3.Check Balance \n4.Exit \n");
			option = scanner.nextInt();
			switch(option) {
			case 1:
				amountDeposit();
				break;
				
			case 2:
				amountWithdraw();
				break;
				
			case 3:
				checkBankBalance();
				break;
				
			case 4:
				exit();
				break;
				
			default:
				System.out.println("OOPS!!! Something went wrong.....");
				break;
			}
			
		}while(option != 4);
	}
	
	private static double amountDeposit() {
		System.out.println("*********DEPOSIT**********");
		System.out.println("Enter Account Holder Name: ");
		String holder_name = scanner.next();
		scanner.nextLine();
		System.out.println("Enter Account Number: ");
		Long account_number = scanner.nextLong();
		System.out.println("Enter Amount to deposit: ");
		double amount = scanner.nextDouble();
		balance = balance + amount;
		System.out.println("-----------------------------------------------------------------------");
		System.out.println("__________________DETAILS OF TRANSACTION___________________");
		System.out.println("ACCOUNT HOLDER NAME: " + holder_name + "\n" + "ACCOUNT NUMBER: " + account_number + "\n" + "DEPOSIT AMOUNT: " + amount + "\n");
		System.out.println("***********AMOUNT " + amount + " SUCCESSFULLY DEPOSITED***********");
		System.out.println("-----------------------------------------------------------------------");
		return balance;
	}

	private static void checkBankBalance() {
		if(balance <= 10) {
			System.out.println("OOPS!! You have only : " + balance);
		}else if (balance == 0) {
			System.out.println("You have Zero balance :(");
		}else {
			System.out.println("Balance Amount you have: " + balance);
		}
	}

	private static double amountWithdraw() {
		System.out.println("*********WITHDRAW**********");
		System.out.println("Enter Account Holder Name: ");
		String holder_name = scanner.next();
		scanner.nextLine();
		System.out.println("Enter Account Number: ");
		Long account_number = scanner.nextLong();
		System.out.println("Enter Amount to withdraw: ");
		double amount = scanner.nextDouble();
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

	private static void exit() {
		System.out.println("****************Thank You for choosing Us...***********************");
		System.out.println("*********************Have a nice day**************************");
	}
}
