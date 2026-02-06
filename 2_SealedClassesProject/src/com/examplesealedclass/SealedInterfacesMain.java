package com.examplesealedclass;

// same as sealed classes but the final keyword is not allowed to use with interfaces.

sealed interface PaymentMethod permits CreditCard, OnlinePayment, BankTransfer {
	void paymentProcess(double amount);
}

final class CreditCard implements PaymentMethod {

	@Override
	public void paymentProcess(double amount) {
		System.out.println("Processing CreditCard Payment of " + amount);
	}
	
}

final class OnlinePayment implements PaymentMethod {

	@Override
	public void paymentProcess(double amount) {
		System.out.println("Processing Online Payment of " + amount);
	}
	
}

non-sealed class BankTransfer implements PaymentMethod {

	@Override
	public void paymentProcess(double amount) {
		System.out.println("Processing Bank Transfer Payment of " + amount);
	}
	
}

class Transaction extends BankTransfer{
	void transactionMessage() {
		System.out.println("Your transaction successful!");
	}
}

public class SealedInterfacesMain {
	public static void main(String[] args) {
		// creating instance
		PaymentMethod creditCard = new CreditCard();
		creditCard.paymentProcess(1000);
		
		PaymentMethod online = new OnlinePayment();
		online.paymentProcess(1500);

		PaymentMethod bankTransfer = new BankTransfer();
		bankTransfer.paymentProcess(2000);
		
		Transaction transaction = new Transaction();
		transaction.transactionMessage();
		
	}
}
