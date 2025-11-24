/*
 * Written by Sydney Rennie
 */
public class Vehicle {
	private String manuName;
	private int cylinders;
	private String ownersname;
	
	public Vehicle()
	{
		setManuName("none");
		setCylinders(6);
		setOwnersName("none");
	}
	
	public Vehicle(String manuName, int cylinders, String ownersName)
	{
		setManuName(manuName);
		setCylinders(cylinders);
		setOwnersName(ownersName);
	}
	
	public String getManuName()
	{
		return this.manuName;
	}
	
	public void setManuName(String m)
	{
		if(m != null)
		{
		this.manuName = m;
		}
		else
		{
			this.manuName = "none";
		}
	}
	
	public int getCylinders()
	{
		return this.cylinders;
	}
	
	public void setCylinders(int c)
	{
		if(c>0) //says that the number of cylinders has to be more than zero
		{
			this.cylinders = c;
		}
		else
		{
			this.cylinders = 6;
		}
	}
	
	public String getOwnersName()
	{
		return this.ownersname;
	}
	
	public void setOwnersName(String o)
	{
		if(o != null) //says that the owners name can't be null
		{
			this.ownersname = o;
		}
		else
		{
			this.ownersname = "none";
		}
	}
	
	public boolean equals(Vehicle a)
	{
		return a != null &&				
				getManuName() == a.getManuName() &&
				getCylinders() == a.getCylinders() &&
				getOwnersName() == a.getOwnersName();
	}
	
	public String toString()
	{
		return "Manufacturer's Name: " + getManuName() + "\n" +
				"Number of Cylinders: " + getCylinders() + "\n"+
				"Owner's Name: " + getOwnersName() + "\n";
				
	}
}
