// Name - Darshdeep Singh
// CS 3810 Assignment 1 
public class CellPhone 
{
	private String Brand;
	private String Model;
	private int Year;
	private double Price;
	private int ScreenHeight;
	private int ScreenWidth;
	private int ScreenLength;
	
	public CellPhone(double p, String b, String m, int y, int h, int w, int l)
	{
		Price = p;
		Brand = b;
		Model = m;
		Year = y;
		ScreenHeight = h;
		ScreenWidth = w;
		ScreenLength = l;
	}
	
	public String getBrand()
	{
		return Brand;
	}
	
	public void setBrand(String newBrand)
	{
		Brand = newBrand;
	}
	
	public String getModel()
	{
		return Model;
	}
	
	public void setModel(String newModel)
	{
		Model = newModel;
	}
	
	public int getYear()
	{
		return Year;
	}
	
	public void setYear(int newYear)
	{
		Year = newYear;
	}
	
	public double getPrice()
	{
		return Price;
	}
	
	public void setPrice(double newPrice)
	{
		Price = newPrice;
	}
	
	public int getScreenHeight()
	{
		return ScreenHeight;
	}
	
	public void setScreenHeight(int h)
	{
		ScreenHeight = h;
	}
	
	
	public int getScreenWidth()
	{
		return ScreenWidth;
	}
	
	public void setScreenWidth(int w)
	{
		ScreenWidth = w;
	}
	
	public int getScreenLength()
	{
		return ScreenLength;
	}
	
	public void setScreenLength(int l)
	{
		ScreenLength = l;
	}
	
	@Override
	public String toString()
	{
		return "CellPhone: " + Brand + " " + Model + ", Year: " + Year + ", Resolution: " + ScreenHeight + " X " + ScreenWidth + ", Length: " + ScreenLength + ", Price: $" + Price;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(obj == null || !(obj instanceof CellPhone))
			return false;
		
		CellPhone other = (CellPhone) obj;
		
		return this.Model.equals(other.getModel()) && this.Brand.equals(other.getBrand()) && this.Year == other.getYear();
	}
}