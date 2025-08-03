import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("=== Java Calculator");
		
		while (true) {
			
			System.out.print("\nEnter first number (or type 'q' to quit) :");
			String firstInput = input.next();
			
			if(firstInput.equalsIgnoreCase("q")){ 
				System.out.println("Goodby!");
				System.out.println("Have a good day !!");
				break; //exit the loop
			
			}
			
			double num1;
			try {
				num1 = Double.parseDouble(firstInput);
			}catch (NumberFormatException e) {
				System.out.println("Invalid number. Try again.");
				continue;
			}
			
			System.out.print("\nEnter second number:");
			double num2 = input.nextDouble();
			
			System.out.print("\nChoose operation (+, -, *, /):");
			char op = input.next().charAt(0);
			
			double result;
			
			switch (op) {
			case '+':
				result = num1 + num2;
				break;
				
			case '-': 
				result = num1 - num2;
				break;
			case '*': 
				result = num1 * num2;
				break;
			case '/': 
				result = num1 /num2;
				break;
				
				default: 
					System.out.println("Cannot divide by zero!");
					continue;
			}
			System.out.println("Result: " + result);
		}
		
		input.close();
	}

}
