package english_exercises_part2;

import java.util.Scanner;

public class Exercise06 {

	public static void main(String[] args) {
		
		// Create a scanner 
		Scanner reader = new Scanner(System.in);
		
		//Declare an int variable for the total students
		int totalStudents;
		
		//Declare an int variable for the team size
		int teamSize;
		
		//Declare an int variable for the teams formed
		int teamsFormed;
		
		//Declare an int variable for the students left
		int studentsLeft;
		
		//Ask the total of students 
		System.out.println("Enter the total number of students: ");
		
		//Read the variable 
		totalStudents = reader.nextInt();
		
		//Ask the number of student per team
		System.out.println("Enter the team size: ");
		
		//Read the variable 
		teamSize = reader.nextInt();
		
		//Calculate how many teams can be formed
		teamsFormed = totalStudents / teamSize;
		
		//Calculate how many students are without a team
		studentsLeft = totalStudents % teamSize;
		
		//Show the number of complete teams
		System.out.println("Number of teams formed: " + teamsFormed);
		
		//Show the number of students are without a team
		System.out.println("Number of students without a team: " + studentsLeft);
		
		// Close scanner
		reader.close(); 
	}

}
