package english_exercises_part2;

import java.util.Scanner;

import javax.swing.tree.FixedHeightLayoutCache;

public class Exercise05 {

	public static void main(String[] args) {
		
		// Create a scanner 
		Scanner reader = new Scanner(System.in);
		
		//Declare the double variable weight
		double weight;
		
		//Declare the double variable heightMeters
		double height;
		
		//Declare the double variable BMI
		double bmi;
		
		//Ask user for weight
		System.out.print("Enter your weight in kg: "); 
		
		//Read the weight
		weight = reader.nextDouble();
		
		//Ask user for height
		System.out.print("Enter your height in meters: "); 
		
		//Read the height
		height = reader.nextDouble();
		
		//Calculate the BMI
		bmi = weight/(height * height);
		
		//Show the BMI
		System.out.println("Your BMI is: " + bmi);
		
		// Close scanner
		reader.close(); 
	}

}
