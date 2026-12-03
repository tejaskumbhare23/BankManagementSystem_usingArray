package com.expo.bankApplication.validation;

import java.util.Scanner;

public class Validation {

	public static long getAccountNumber() {
		long accountNumber = (long) (Math.random() * Math.pow(10, 12));
		return accountNumber;

	}

	public static long getContactNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Contact Number :");
		long contactNumber = sc.nextLong();
		if (contactNumber > 6000000000l && contactNumber < 10000000000l) {
			return contactNumber;
		} else {
			System.out.println("Invalid Contact Number");
			System.out.println("Enter Correct Number"); 
			return getContactNumber();
		}

	}
	
	public static String getAdhaarNumber() {
		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter 12 digit AdhaarCard Number");
			String adharNumber = sc.next();
			String aNumber = "[2-9]{1}[0-9]{3}[0-9]{4}[0-9]{4}";
			if (adharNumber.matches(aNumber)) {
				return adharNumber;
			}
			System.out.println("Invalid Adhar Number");
		}

	}

	public static double accountOpeningBalance() {
		Scanner sc = new Scanner(System.in);
		double balance = sc.nextDouble();
		if (balance > 999) {
			return balance;
		} else {
			System.out.println("Account Opening balanace Should Be Minimum 1000 rs...");
			return accountOpeningBalance();
		}
	}

	public static String validatePanNo() {
		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Pan No");
			String panNo = sc.next();
			String str = "[A-Z]{5}[0-9]{4}[A-Z]{1}";
			if (panNo.matches(str)) {
				return panNo;
			}
			System.out.println("Invalid Pan number");
		}
	}

	public static String validateName() {
		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Name");
			String name = sc.next();
			String str = "[A-Z a-z]+";
			if (name.matches(str)) {
				return name;
			}
			System.out.println("invalid name plz enter in character");

		}

	}
	
	public static String validateEmail() {
		while (true) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Email");
			String email = sc.next();
			String str = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

			if (email.matches(str)) {
				return email;
			}
			System.out.println("invalid email");

		}
	}

}
