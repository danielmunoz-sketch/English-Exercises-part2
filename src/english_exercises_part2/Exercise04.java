package english_exercises_part2;

import java.util.Scanner;

public class Exercise04 {

	public static void main(String[] args) {
		
		// Create a scanner 
		Scanner reader = new Scanner(System.in); 
		
		//Declare the double variable kg
		double kg;
		
		//Declare the double variable pounds
		double pounds;
		
		//Ask user for pounds
		System.out.print("Enter value in pounds: "); 
		
		//Read pounds
		pounds = reader.nextDouble(); 
		
		//Convert pounds to kg
		kg = pounds / 2.2; 
		
		// Show the kg
		System.out.println("Value in kg: " + kg); 
		
		// Close scanner
		reader.close(); 
	}

}
