package week132;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class FleetBikeRideSimulatorAPP {
	
	static Scanner userinput = new Scanner(System.in);
	
	// Method for making sure the user can only enter the three options for change:
	static String selectChange(String prompt) {
		System.out.print(prompt);
		while (true) {
			String answer = userinput.nextLine();
			answer = answer.toLowerCase();
			if (answer.equals("g") || answer.equals("s") || answer.equals("c")) {
				return answer;
			}
			else {
				System.out.println("Invalid input. Please enter \"g\", \"s\", or \"c\"");
				continue;
			}
		}
	}
	
	// Method for making sure the user can only enter the three options for change:
	static String yesOrNo(String message) {
		String response;
		while (true) {
			System.out.print(message);
			response = userinput.nextLine();
			response = response.toLowerCase();
			if (response.equals("yes") || response.equals("no")) {
				return response;
			}
			else {
				System.out.println("Please enter \"yes\" or \"no\".");
				continue;
			}
			
		}
	}
	
	// Method for trapping InputMismatchException error on integers:
	static int intTry(String message) {
		int response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextInt();
				userinput.nextLine();
				return response;
			} 
			catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer number (no decimal point).\n");
				userinput.nextLine();
				continue;
			}
		}
	}
	
	// Method for ensuring that an entered integer is between a certain range:
	static int intTryRange(String message, int start, int end) {
		int validNumber;
		while (true) {
			validNumber = intTry(message);
			if (validNumber >= start && validNumber <= end) {
				return validNumber;
			}
			else {
				System.out.format("Please enter a number between %d and %d.\n\n", start, end);
				continue;
			}
		}
	}
	
	public static void main(String[] args) {
		// Introduce the user to the program.
		System.out.println("Welcome to the Bike Ride Simulator!");
	
		// Make a bike array:
		Bicycle[] bikes = new Bicycle[6];
		
		// Ask the user if they would like to input a bike:
		String again = yesOrNo("Would you like to input information about a bike?"
				+ "\nEnter \"yes\" or \"no\": ");
		
		int count = 0;
		while (again.equals("yes") && count <= 5) {
			
			// Have the user enter information about their bike:
			System.out.print("\nOwner: ");
			String owner = userinput.nextLine();
			
			System.out.print("Type: ");
			String type = userinput.nextLine();
			
			System.out.print("Current gear: ");
			int gear = userinput.nextInt();
			userinput.nextLine();
			
			System.out.print("Current speed: ");
			int speed = userinput.nextInt();
			userinput.nextLine();
			
			System.out.print("Current cadence: ");
			int cadence = userinput.nextInt();
			userinput.nextLine();
			
			// Make a new bike:
			bikes[count] = new Bicycle(cadence, speed, gear, type, owner);
			
			// Ask the user if they would like to input another bike:
			again = yesOrNo("\nWould you like to input information about another bike? "
					+ "\nEnter \"yes\" or \"no\": ");
			
			if (again.equals("yes")) {
				count++;
			}
		}
		
		// Show the user their bike details:
		System.out.println();
		for (int i = 0; i <= count; i++) {
			System.out.println("Bike " + (i+1) + ":");
			System.out.println(bikes[i].getInfo());
			System.out.println();
		}
		
		// Have the user change information about their bike:
		again = "yes";
		while (again.equals("yes")) {
			
			// Ask them which bike they would like to edit information about:
			int bikeNumber = intTryRange("Which bike would you like to edit information about? Enter its number: ", 
									1, (count+1));
			
			// Have the user select gear, speed, or cadence to change:
			String choice = selectChange("\nEnter \"g\", \"s\", or \"c\" to adjust the gear, "
				+ "\nspeed, or cadence, respectively, of bike number " + bikeNumber + ": ");
			
			// Allow the user to change what they chose:
			if (choice.equals("g")) {
				int newValue = intTry("\nEnter what you would like to change the gear to."
						+ "\nEnter whole numbers only: ");
				bikes[(bikeNumber-1)].setGear(newValue);
			}
			else if (choice.equals("s")) {
				int newValue = intTry("\nEnter what you would like to change the speed to."
						+ "\nEnter whole numbers only: ");
				bikes[(bikeNumber-1)].setSpeed(newValue);
			}
			else if (choice.equals("c")) {
				int newValue = intTry("\nEnter what you would like to change the cadence to."
						+ "\nEnter whole numbers only: ");
				bikes[(bikeNumber-1)].setCadence(newValue);
			}
			
			// Show the user the bike ride's new status:
			System.out.println("\n" + bikes[(bikeNumber-1)].getInfo());
			
			// Ask the user if they would like to change anything else:
			again = yesOrNo("\nWould you like to change anything else about any of your bikes' statuses?"
					+ "\nEnter \"yes\" or \"no\": ");
		}
		
		// If the user is done:
		System.out.println("\nThank you for using the bike ride simulator!"
				+ "\nThe bikes have reached their destination.");
		
		// Find the highest speed:
		int[] speeds = new int[(count+1)];
		for (int i = 0; i <= count; i++) {
			speeds[i] = bikes[i].getSpeed();
		}
		Arrays.sort(speeds);
		int highest = speeds[count];
		
		// Find the bike(s) going that speed:
		List<Integer> fastestBikes = new ArrayList<>();
		for (int i = 0; i <= count; i++) {
			if (highest == bikes[i].getSpeed()) {
				fastestBikes.add(i+1);
			}
		}
		
		// Print the bikes that were going the fastest:
		System.out.print("\nThe fastest bike(s) at the end of the ride was bike number ");
		for (int i = 0; i < fastestBikes.size(); i++) {
			if (i == (fastestBikes.size()-1) && i != 0) {
				System.out.print("and " + fastestBikes.get(i) + " ");
			}
			else {
				System.out.print(fastestBikes.get(i) + ", ");
			}
		}
		System.out.print("at " + highest + "mph\n");
		
		// Give the bikes a final status:
		System.out.println("\nTime to park the bikes.");
		
		// Reset the info and show the user the bikes' final status:
		for (int i = 0; i <= count; i++) {
			bikes[i].setGear(1);
			bikes[i].setSpeed(0);
			bikes[i].setCadence(0);
			System.out.println("\nBike " + (i+1) + ":");
			System.out.println(bikes[i].getInfo());
		}
		
		// Tell the user the program ended:
		System.out.println("\nProgram ended.");
	}

}
