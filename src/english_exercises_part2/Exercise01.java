package english_exercises_part2;

import java.util.Scanner;

public class Exercise01 {

	public static void main(String[] args) {
		//Create a scanner for enter the variables
		Scanner reader = new Scanner(System.in);
		
		//Declare the price variable
		double price;
		
		//Declare the tax variable
		double tax;
		
		//Show program title 
		System.out.println("Program to calculate new price with tax");
		 
		//Show the enter price line 
		System.out.print("Enter price: ");
		 
		//Read the user input for price
		price = reader.nextDouble();
		 
		//Show the enter tax line
		System.out.println("Enter tax: ");
		
		//Read the user input for tax
		tax = reader.nextDouble();
		
		//Calculate the price with tax
		price = price * (1 + tax / 100);
		
		//Show the price with tax
		System.out.println("The new price with tax is: " + price );
		
		//Close the scanner
		reader.close();
	}

}
