package com.javaintroduction.methods;

public class OnlineShoppingSystem {
	
	public static void displayStoreName() {
		System.out.println("Store Name is Clothes");
		System.out.println("Welcome to the Store");
	}
	
	public static void displayStroreAddress() {
		System.out.println("Address is Hyderbad");
		System.out.println("Contact Number is 1234567988");
		System.out.println("Email address is Shopping123@gmail.com");
	}
	
	public static void displayWorkingHours() {
		System.out.println("Woriking Hours 9:0 AM to 6:0 PM");
	}
	
	public static void displayPaymentMethod() {
		System.out.println("Cash payment only will accept");
	}
	
	public static void displayReturnPolicy() {
		System.out.println("Once you purchased items are not Returned");
	}
	 void displayProductDetails() {
		 System.out.println("Product is Clothes");
		 System.out.println("Details of the product is Cotton");
		 System.out.println("Price is 5000");
	 }
	 
	 void addProductToCart() {
		 System.out.println("Product is Aadded to your Cart");
	 }
	 
	 void applyDiscount() {
		 System.out.println("Discount 500 is Applied");
	 }
	 
	 void trackOrder() {
		 System.out.println("Your order Id is 123456");
		 System.out.println("Tracking your order");
	 }
	 
	 void cancelOrder() {
		 System.out.println("Cancelation in not available");
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OnlineShoppingSystem S1 = new OnlineShoppingSystem();
		
		displayStoreName();
		displayStroreAddress();
		displayWorkingHours();
		displayPaymentMethod();
		displayReturnPolicy();
		S1.displayProductDetails();
		S1.addProductToCart();
		S1.applyDiscount();
		S1.trackOrder();
		S1.cancelOrder();
	
		
		

	}

}
