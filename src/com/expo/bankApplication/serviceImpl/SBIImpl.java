package com.expo.bankApplication.serviceImpl;

import java.text.BreakIterator;
import java.util.Scanner;

import com.expo.bankApplication.model.Account;
import com.expo.bankApplication.service.RBI;
import com.expo.bankApplication.validation.Validation;

public class SBIImpl implements RBI {

	Scanner sc = new Scanner(System.in);
	Account[] accounts = new Account[Constant.maxSize];

	boolean isCreated=true;

	@Override
	public void createAccount() {

		System.out.println("Enter how many account do you want to create :");
		int n = sc.nextInt();
		if (n < Constant.maxSize) {
			for (int i = 0; i < n; i++) {

				Account ac = new Account();

//				System.out.println("Enter Account No :");
				long accountNumber = Validation.getAccountNumber();
				ac.setAccountNumber(accountNumber);

//				System.out.println("Enter Name :");
				ac.setName(Validation.validateName());
				
//				System.out.println("Enter AdharCard No :");
				String adhaarNumber = Validation.getAdhaarNumber();
				ac.setAdharcardNumber(adhaarNumber);
				
//				System.out.println("Enter panCard Number :");
				ac.setPancardNumber(Validation.validatePanNo());

//				System.out.println("Enter Contact number :");
				long contactNumber = Validation.getContactNumber();
				ac.setContact(contactNumber);
				
//				System.out.println("Enter Email ");
				
				ac.setEmail(Validation.validateEmail());
				
				System.out.println("Enter Account Balance to be Add :");
				double accountOpeningBalance = Validation.accountOpeningBalance();
				ac.setAccountBalance(accountOpeningBalance);

				accounts[i] = ac;
				System.out.println(ac.getAccountNumber());

			}
			System.out.println("Account Created");

		}

	}

	@Override
	public void showAccountDetails() {
		System.out.println("Enter Account Number :");
		long accontNo = sc.nextLong();
		boolean isFound=false;

		for(Account ac:accounts) {
			if(ac!=null && accontNo==ac.getAccountNumber() ) {
			System.out.println(ac);
			isFound=true;
			}
		}
		if(!isFound) {
			System.out.println("Invalid Account Number");
		}

	}

	@Override
	public void showAccountBalance() {

		System.out.println("Enter Account Number :");
		long accontNo = sc.nextLong();
		boolean isFound=false;
		for(Account ac:accounts) {
			if(ac!=null && accontNo==ac.getAccountNumber()) {
				System.out.println(ac.getAccountBalance());
				isFound=true;
			}
		}
		if(!isFound) {
			System.out.println("Account Not Found");
		}

	}

	@Override
	public void withdrawMoney() {

		System.out.println("Enter Account number :");
		long accontNo = sc.nextLong();
		boolean isFound=false;

		for(Account ac:accounts) {
		if (ac!=null && accontNo == ac.getAccountNumber()) {
			System.out.println("Enter Amount To be Withdraw :");
			double amount = sc.nextDouble();
			if(amount>0 && amount<=ac.getAccountBalance()) {
			double updatedBalance = ac.getAccountBalance() - amount;
			ac.setAccountBalance(updatedBalance);
			System.out.println("Updated Balance :" + ac.getAccountBalance());
			}else {
				System.out.println("their is no sufficient balance");
			}
			 isFound=true;

		} 
		}
		if(!isFound) {
			System.out.println("Invalid Account Number");
		}
	}

	@Override
	public void depositMoney() {

		System.out.println("Enter Account number :");
		long accountNo = sc.nextLong();
		boolean isFound=false;

		for(Account ac:accounts) {
		if (ac!=null && accountNo == ac.getAccountNumber()) {
			System.out.println("Enter Amount to Be Deposit :");
			double amount = sc.nextDouble();
			if(amount>0) {
			double updatedBalance = ac.getAccountBalance() + amount;
			ac.setAccountBalance(updatedBalance);
			System.out.println("Updated Balance :" + ac.getAccountBalance());

			}else {
				System.out.println("Amount cant be in negative");
			}
			 isFound=true;

		}
		}
		if(!isFound) {
			System.out.println("Invalid Account Number");

		}
		
	}

	@Override
	public void updateAccountDetails() {

		
		if (isCreated == true) {

			System.out.println("Enter Account Number :");
			long accountNo = sc.nextLong();
			boolean isFound=false;
			for(Account ac:accounts) {
			if (ac!=null  && accountNo == ac.getAccountNumber()) {
				
				isFound=true;

				System.out.println("1.Update Name");
				System.out.println("2.Update Email");
				System.out.println("3.Update Contact");
				System.out.println("4.Exit");
				System.out.println("________________________");
				System.out.println("________________________");
				System.out.println("Enter Your Choice to Update Info:");

				int choice = sc.nextInt();

				switch (choice) {
				case 1:
					System.out.println("Current Name :" + ac.getName());
					System.out.println("Enter New Name :");
					String name = sc.next();
					ac.setName(name);
					System.out.println("Name Updated Successfully To " + name);
					break;

				case 2:
					System.out.println("Current Email :" + ac.getEmail());
					System.out.println("Enter New Email :");
					String email = sc.next();
					ac.setEmail(email);
					System.out.println("Email Updated Successfully to " + email);
					break;

				case 3:
					System.out.println("Current Contact :" + ac.getContact());
					System.out.println("Enter New Contact :");
					long contactNumber = Validation.getContactNumber();
					ac.setContact(contactNumber);
					System.out.println("Contact Updated Successfully to " + contactNumber);
					break;

				case 4:
					System.out.println("Thanks for Updating Details !!...");
					break;

				default:
					System.out.println("Invalid Choice plz Enter Correct Choice");
					break;

				}
				break;

			}
			

		} 
			if(!isFound) {
			System.out.println("Account Doesnt Exist");
		}
			
		}	else {
			System.out.println("You Havent Created Account yet,First Create the Account To Access the Features...");
		
	}
	
			
	}
}
