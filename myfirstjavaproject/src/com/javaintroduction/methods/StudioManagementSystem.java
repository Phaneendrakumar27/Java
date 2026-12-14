package com.javaintroduction.methods;

import java.util.Scanner;

public class StudioManagementSystem {

	static Scanner sc = new Scanner(System.in);

	String getStudioName(String city) {
		return city + " Photography Studio";
	}

	double calculatePackagePrice(double basePrice, int extraPhotos) {
		System.out.println("Base price is " + basePrice);
		int extra = 20 * extraPhotos;
		System.out.println("Extra photos price is " + extra);
		double total = basePrice + extra;
		System.out.println("The total Price of your photos are " + total);
		return total;
	}

	String getPhotoSize(char photoSize) {
		if (photoSize == 'S' || photoSize == 's') {
			return "Small";
		} else if (photoSize == 'M' || photoSize == 'm') {
			return "Medium";
		} else if (photoSize == 'L' || photoSize == 'l') {
			return "Large";
		} else {
			return "Invalid Size";
		}
	}

	boolean isWeekendBooking(String day) {
		if (day == "saturday") {
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		return day != null;
	}

	double calculateDiscount(double amount, double discount) {
		double disc = (amount * discount) / 100;
		return disc;
	}

	String generateBookingSummary(String cusName, String packageName, int photoCount) {
		System.out.println("Customer namer is " + cusName);
		System.out.println("Package is " + packageName);
		System.out.println("Photo count is " + photoCount);
		return ("cusName,packageName,photoCount");
	}

	double calculateFinalBill(double packagePrice, double albumPrice, double discount) {
		return ((packagePrice + albumPrice) * discount) / 100;
	}

	String getPhotoCategory(int photoCount) {
		if (photoCount < 5) {
			System.out.println("Basic category");
		} else if (photoCount <= 10) {
			System.out.println("Standard category");
		} else {
			System.out.println("Premium category");
		}
		return "photoCount";
	}

	boolean isRetouchingIncluded(String packageName) {
		return packageName.equalsIgnoreCase("Premium");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudioManagementSystem S1 = new StudioManagementSystem();

		System.out.println("Enter city:");
		String city = sc.nextLine();

		String studioName = S1.getStudioName(city);
		System.out.println("Studio Name: " + studioName);

		System.out.println("Enter Base Price :");
		double basePrice = sc.nextDouble();
		System.out.println("Enter extra per photo price :");
		int extra = sc.nextInt();
		S1.calculatePackagePrice(basePrice, extra);

		System.out.println("Enter photo size :");
		char size = sc.next().charAt(0);
		String result = S1.getPhotoSize(size);
		System.out.println("Photo Size :" + result);

		System.out.println("enter day :");
		sc.nextLine();
		String day = sc.nextLine();
		S1.isWeekendBooking(day);

		System.out.println("Enter amount :");
		double amt = sc.nextDouble();
		System.out.println("Enter discount :");
		double dis = sc.nextDouble();
		double disc = S1.calculateDiscount(amt, dis);
		System.out.println("Discount amount is " + disc);

		System.out.println("Enter customer name :");
		sc.next();
		String cus = sc.nextLine();
		System.out.println("Enter package is :");
		String pac = sc.nextLine();
		System.out.println("Enter photo count :");
		int count = sc.nextInt();
		S1.generateBookingSummary(cus, pac, count);

		System.out.println("Enter Package Price :");
		double pacprice = sc.nextDouble();
		System.out.println("Enter album  Price :");
		double albprice = sc.nextDouble();
		System.out.println("Enter discount percentage :");
		double disco = sc.nextDouble();
		double finalBill = S1.calculateFinalBill(pacprice, albprice, disco);
		System.out.println("The final bill is " + finalBill);

		System.out.println("Enter photo count :");
		int count1 = sc.nextInt();
		S1.getPhotoCategory(count1);

		System.out.println("Enter package name :");
		String pack = sc.nextLine();
		boolean reactouching = S1.isRetouchingIncluded(pack);
		System.out.println("reactouching Combination " + reactouching);
	}

}
