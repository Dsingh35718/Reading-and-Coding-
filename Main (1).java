// Name - Darshdeep Singh
// CS 3810 Assignment 1 
public class Main 
{
	public static void main(String[] args)
	{
		CellPhone Apple = new CellPhone(699.99, "Apple", "Iphone 15", 2023, 1170,2532, 146);
		CellPhone Samsung = new CellPhone(499.99, "Samsung", "Galaxy S24", 2022, 1080,2400, 155);
		
		//Print Apple phone details line by line 
		System.out.println("Apple Phone Details");
		System.out.println("Brand: " + Apple.getBrand());
		System.out.println("Model: " + Apple.getModel());
		System.out.println("Price: $" + Apple.getPrice());
		System.out.println("Year: " + Apple.getYear());
		System.out.println("Screen Height: " + Apple.getScreenHeight());
		System.out.println("Screen Width: " + Apple.getScreenWidth());
		System.out.println("Screen Length: " + Apple.getScreenLength());
		
		System.out.println(); // Blank Line
		
		
		//Print Samsung phone details line by line 
		System.out.println("Samsung Phone Details");
		System.out.println("Brand: " + Samsung.getBrand());
		System.out.println("Model: " + Samsung.getModel());
		System.out.println("Price: $" + Samsung.getPrice());
		System.out.println("Year: " + Samsung.getYear());
		System.out.println("Screen Height: " + Samsung.getScreenHeight());
		System.out.println("Screen Width: " + Samsung.getScreenWidth());
		System.out.println("Screen Length: " + Samsung.getScreenLength());
	}
}