package english_exercises_part2;

import java.util.Scanner;

public class Exercise03 {

	public static void main(String[] args) {
		
		//Create a scanner
		Scanner reader = new Scanner(System.in);
		
		//Declare the double variable length
		double length;
		
		//Declare the double variable height
		double height;
		
		//Declare the double variable area
		double area;
		
		//Declare the double variable perimeter
		double perimeter;
		
		//Ask the length of the rectangle
		System.out.print("Enter the length of the rectangle: ");
		
		//Read the length
		length = reader.nextDouble();
		
		//Ask the height of the rectangle
		System.out.print("Enter the height of the rectangle: ");
		
		//Read the height
		height = reader.nextDouble();
		
		//Calculate the area
		area = length * height ;
		
		//Calculate the perimeter
		perimeter = 2 * (length + height);		
		
		//Show the area
		System.out.println("Area of the rectangle: " + area);
		
		//Show the perimeter
		System.out.println("Perimeter of the rectangle: " + perimeter);
		
		//Close the scanner
		reader.close();
	}

}
