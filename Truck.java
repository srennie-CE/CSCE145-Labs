/*
 * Written by Sydney Rennie
 */
//allows for the truck to pull from vehicle class
public class Truck extends Vehicle { 
	private double loadCap;
	private double towCap;
	
	public Truck()
	{
		super();  //calls the vehicle class constructors
		setLoadCap(1.0);
		setTowCap(1.0);
	}
	
	public Truck(String manuName, int cylinders, String ownersName, double loadCap, double towCap)
	{
		super(manuName, cylinders, ownersName);
		setLoadCap(loadCap);
		setTowCap(towCap);
	}
	
	public double getLoadCap()
	{
		return this.loadCap;
	}
	
	public void setLoadCap(double lc)
	{
		if(lc>0)
		{
			this.loadCap = lc;
		}
		else
		{
			this.loadCap = 1.0;
		}
	}
	
	public double getTowCap()
	{
		return this.towCap;
	}
	
	public void setTowCap(double tc)
	{
		if(tc>0)
		{
			this.towCap= tc;
		}
		else
		{
			this.towCap = 1.0;
		}
	}
	
	public boolean equals(Truck t)
	{
		return t != null &&	
				super.equals(t)&&
				getLoadCap() == t.getLoadCap() &&
				getTowCap() == t.getTowCap();
	}
	
	public String toString()
	{
		return super.toString() + 
				"Towing Capacity: " + getTowCap() + "\n" +
				"Load Capacity: " + getLoadCap() + "\n";
	}
	
}
