import java.util.Scanner;

public class GradeChecker {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("=== Grade Checker ===");
		System.out.println("Type 'exit' to quit.");
		
		while (true) {
			System.out.print("\nEnter your score (0 - 100): ");
			String userInput = input.next();
			
			//Exit if user type "exit"
			
			if(userInput.equalsIgnoreCase("exit")) {
				System.out.println("Groodbye!");
				
			break;
				}
			
			int score;
			
			try {
				score = Integer.parseInt(userInput);
			}catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a number");
				continue;
			}
			
			//Grade logic
			if(score >= 90 && score <= 100) {
				System.out.println("Grade A");
			}else if (score >= 80) {
				System.out.println("Grade B");
			}else if (score >= 70) {
				System.out.println("Grade C");
			}else if (score >= 60) {
				System.out.println("Grade D");
			}else if (score >= 0) {
				System.out.println("Grade F");
			}else {
				System.out.println("Invaid score. Must be between 0 and 100.");
			}
			
			
		}
		
		input.close();
		
	}

}
