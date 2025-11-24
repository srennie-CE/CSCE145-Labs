/*
 * Written By Sydney Rennie
 */
public class Wheel {
	private double diameter;
	private double width;
	
	public Wheel()
	{
		this.diameter = 16;
		this.width = 1;
	}
	
	public Wheel(double Diameter, double Width)
	{
		setDiameter(diameter);
		setWidth(width);
	}
	
	public double getDiameter()
	{
		return this.diameter;
	}
	
	public void setDiameter(double d)
	{
		if(d >= 16 && d <= 55)   // says the diameter has to be between 16 and 55
		{
			this.diameter = d;
		}
		else
		{
			this.diameter = 16;
		}
	}
	public double getWidth()
	{
		return this.width;
	}
	
	public void setWidth(double w) 
	{
		if(w >= 1 && w <= 2.5)    //says width has to be between 1 and 2.5
		{
			this.width = w;
		}
		else
		{
			this.width = 1;
		}
	}
	
	public String toString()  
	{
		return "[Wheel] Diameter:"+getDiameter() + " "+
				"Width:"+getWidth();
	}
	
	public boolean equals(Wheel a)
	{
		return a != null &&				
		getDiameter() == a.getDiameter() &&
		getWidth() == a.getWidth();
	}
}
