import java.util.ArrayList;
import java.util.Scanner;



public class GrademenuSystem {

	public static void main(String[] args) {
		
	Scanner scanner = new Scanner(System.in);
	ArrayList<String> studentNames = new ArrayList<>();
	ArrayList<Character> studentGrades = new ArrayList<>();

	boolean running = true;
	
	while (running) {
		
		//===show Menu===
		
		System.out.println("\n=== Grade Cheaker Menu ===");
		System.out.println("1. Add Student and Grade");
		System.out.println("2. Show All Students and Grade");
		System.out.println("3. Exit");
		System.out.println("Choose an option (1 - 3): ");
		
		
		String choice = scanner.nextLine();
		
		switch (choice) {
		
		case "1":
					//Add Student and Grade
		System.out.println("Enter student name:");
		String name = scanner.nextLine();
		
		System.out.println("Enter " + name + "'s score (0 - 100): ");
		int score;
		try {
			score = Integer.parseInt(scanner.nextLine());
		}catch (NumberFormatException e) {
			System.out.println("Invalid score! Please enter a number. ");
			break;
			
		}
		
		if(score <0 || score > 100) {
			
			System.out.println("Score must be between 0 to 100.");
			break;
		}
		
		
		char grade;
		if(score >= 90) grade = 'A';
		else if (score >= 80) grade = 'B';
		else if (score >= 70) grade = 'C';
		else if (score >= 60) grade = 'D';
		else grade ='F';
		
		
		studentNames.add(name);
		studentGrades.add(grade);
		System.out.println("Student " + name + "has grade: " + grade);
		break;
		
		case "2":
			//show all student
			System.out.println("\n--- Student Grade List ---");
			if (studentNames.isEmpty()) {
				System.out.println("No student added yet.");
			}else {
				for (int i = 0; i< studentNames.size(); i++) {
					System.out.println((i + 1) + ". " + studentNames.get(i) + " -Grade:" + studentGrades.get(i));
					
				}
			}
			break;
			
		case "3":
			//Exit 
			
			System.out.println("Exiting... Goodbye!");
			running = false;
			break;
			
			default:
				System.out.println("Invalid choice! Please enter 1, 2 or 3.");
				
		}
	}
		
	scanner.close();
		
		
	}

}
