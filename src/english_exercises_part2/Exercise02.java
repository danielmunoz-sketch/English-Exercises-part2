package english_exercises_part2;

import java.util.Scanner;

public class Exercise02 {

	public static void main(String[] args) {
		
		//Create a scanner
		Scanner reader = new Scanner(System.in);
		
		//Declare the int variable age
		int age;
		
		//Declare the int variable currentYear
		int currentYear;
		
		//Declare the int variable birthYear
		int birthYear;
		
		//Ask user's age
		System.out.print("Enter your age: ");
		
		//Read the age
		age = reader.nextInt();
		
		//Set the current year
		currentYear = 2025;
		
		//Calculate the birth year
		birthYear = currentYear - age ;
		
		//Show the birth year
		System.out.println("You were born in " + birthYear);
		
		//Close the scanner
		reader.close();
	}

}
