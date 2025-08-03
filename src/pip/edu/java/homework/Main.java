package pip.edu.java.homework;

public class Main {

	public static void main(String[] args) {
		
		//Create a object of Rectangle
		Rectangle myRect = new Rectangle();
		
		//Set dimensions
		myRect.setDimensions(50, 10); //width= 50, Height = 10
		
		//Get and print area
		int result = myRect.getArea();
		System.out.println("Area of the rectangle is: " + result);

	}

}
