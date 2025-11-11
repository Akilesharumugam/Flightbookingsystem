package com.Flightbookingsystem;

public class Admin extends User{
	public Admin(String name) {
		super(name);
	}
	@Override
	public void showMenu() {
		System.out.println("Welcome"+name+" - flight Booking system");
		System.out.println("1.Register Passenger");
		System.out.println("2.View flight");
		System.out.println("3.Book flight ");
		System.out.println("4.View Bookings");
		System.out.println("5.Search flights");
		System.out.println("6.Exit");
	}

}
