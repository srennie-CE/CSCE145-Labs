/*
 * Written by Sydney Rennie
 */
public class Car extends Vehicle {
	private double mileage;
	private int passengers;
	
	public Car()
	{
		setMileage(1.0);
		setPassengers(1);
	}
	
	public Car(String manuName, int cylinders, String ownersName, double mileage, int passengers)
	{
		super(manuName, cylinders, ownersName);
		setMileage(mileage);
		setPassengers(passengers);
	}
	
	public double getMileage()
	{
		return this.mileage;
	}
	
	public void setMileage(double m)
	{
		if(m>0)
		{
			this.mileage = m;
		}
		else
		{
			this.mileage = 1.0;
		}
	}
	
	public int getPassengers()
	{
		return this.passengers;
	}
	
	public void setPassengers(int p)
	{
		if(p>0) //says passengers needs to be greater than 0
		{
			this.passengers = p;
		}
		else
		{
			this.passengers = 1;
		}
	}
	
	public boolean equals(Car c)
	{
		return c != null &&	
				super.equals(c)&&
				getMileage() == c.getMileage() &&
				getPassengers() == c.getPassengers();
	}
	
	public String toString()
	{
		return super.toString() + //calls the vehicles toString method
				"Gas Mileage: " + getMileage() + "\n" +
				"Number of Passengers: " + getPassengers() + "\n";
	}
}
