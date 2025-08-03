package pip.edu.java.homework;

public class Rectangle {

	private int width;
	private int height;
	private int area;
	public void setDimensions(int newWidth, int newHeight) { //This is method named setDimensions
		
		width = newWidth;
		height = newHeight;
		area = width * height;
	}
	public int getArea() {
		
		return area;
	}
	
}
