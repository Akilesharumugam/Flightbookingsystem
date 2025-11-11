package com.Flightbookingsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Flightbookingapp {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in); 
	Admin admin = new Admin("akil");
	
	
	ArrayList<Passenger> passenger = new ArrayList<>();
	ArrayList<Flight> flight = new ArrayList<>();
	ArrayList<Booking> booking = new ArrayList<>();
	
	flight.add(new Flight("AI404","Mumbai","coimbatore",6600));
	flight.add(new Flight("ING345","DUBAI","UDUMAPLET",9879));
	
	int passengerIdCounter =1;
	while(true) {
		admin.showMenu();
		System.out.println("Enter your choice:");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("Enter Passenger Name");
			String pname = sc.nextLine();
			System.out.println("Enter Contact");
			String contact = sc.nextLine();
			
			passenger.add(new Passenger (passengerIdCounter++, pname, contact));
			System.out.println("Passenger Registered!");
			break;
			
		case 2:
			System.out.println("Available Flight:");
			for(Flight f: flight) {
				System.out.println(f.getFlightNo()
						+": "+f.getSource()
						+"-> "+f.getDestination()
						+": Rs."+f.getPrice());
			}
			break;
			
		case 3:
			if(passenger.isEmpty()) {
				System.out.println("Registerr a Passenger Frist...");
				break;
			}
			
			System.out.println("Passenger List:");
			for(Passenger p: passenger) {
				System.out.println(p.getId()+": "+
			p.getName());
			}
			System.out.println("Enter Passenger ID:");
			int pid = sc.nextInt();
			sc.nextLine();
			
			Passenger selectedPssenger = null;
			
			for(Passenger p: passenger) {
				if(p.getId()==pid) {
					selectedPssenger = p;
					break;
				}
			}
			
			if(selectedPssenger == null) {
				System.out.println("Invalid ID");
				break;
			}
			
			System.out.println("Flights:");
			for(int i=0; i<flight.size();i++) {
				System.out.println((i+1)+". "+flight.get(i).getFlightNo());
			}
			System.out.println("Choose Flight Number:");
			int fid = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter Travel Date (dd-mm-yyyy):");
			String date = sc.nextLine();
			
			booking.add(new Booking(selectedPssenger, flight.get(fid-1), date));
			System.out.println("Flight Booked");
			break;
		case 4:
			if(booking.isEmpty()) {
				System.out.println("No Bookings yet");
				break;
			}
			
			for(Booking b: booking)
			{
				b.display();
			}
			break;
			
		case 5:
			System.out.println("Enter Source:");
			String src = sc.nextLine().toLowerCase();
			System.out.println("Enter Destination:");
			String dest = sc.nextLine().toLowerCase();
			
			boolean found = false;
			
			System.out.println("Search Results:");
			for(Flight f:flight) {
				if(f.getSource().toLowerCase().equals(src) && f.getDestination().toLowerCase().equals(dest)) {
					System.out.println(f.getFlightNo()
							+": "+f.getSource()+"-> "+
							f.getDestination()+" - "
							+f.getPrice());
					found = true;
				}
				
			}
			if( !found) {
				System.out.println("No flights found for the selected route");
			}
			break;
			
		case 6:
			System.out.println("Exiting...");
			sc.close();
			System.exit(0);
			break;
			
		default:
			System.out.println("Invalid choice");
			  
		}
	}

	}

}