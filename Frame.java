/*
 * Written By Sydney Rennie
 */
public class Frame {
	private double size;
	private String type;
	
	public Frame()
	{
		this.size=18.5;
		this.type="Diamond";
	}
	
	private static final String[] validTypes = {
			"Diamond", "Step-Through", "Truss", "Penny-Farthing" //says all valid types for frame
			};
	
	public Frame(double size, String type)
	{
		setSize(size);
		setType(type);
	}
	
	public double getSize()
	{
		return this.size;
	}
	
	public void setSize(double s)
	{
		if(s >= 18.5 && s <= 60)  
		{
			this.size = s;
		}
		else
		{
			this.size = 18.5;
		}
	}
	public String getType()
	{
		return this.type;
	}
	
	public void setType(String t)
	{
		if(t.equals("Diamond") || t.equals("Step-Through") || t.equals("Truss") || t.equals("Penny-Farthing")) //tells the code to check for more than null
		{
		this.type = t;
		}
		else
		{
			this.type = "Diamond";
		}
	}
	
	public String toString()
	{
		return "[Frame] Size:"+getSize() + " "+
				"Type:"+getType();
	}
	
	public boolean equals(Frame a)
	{
		return a != null &&				
		getSize() == a.getSize() &&
		getType() == a.getType();
	}

	
}
