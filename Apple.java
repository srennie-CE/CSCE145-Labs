/*
 * Written by Sydney Rennie
 */
public class Apple {
	
	private String name;
	private double weight;
	private double price;
	
	public Apple() //sets the default values
	{
		setName("Gala");
		setWeight(0.0);
		setPrice(0.0);
	}
	private static final String[] validTypes = {
			"RedDelicious", "GoldenDelicious", "GrannySmith"
			};

	public Apple(String name, double weight, double price)
	{
		setName(name);
		setWeight(weight);
		setPrice(price);
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public void setName(String n)
	{
		if(n != null) //says that the name can't be null
		{
		this.name = n;
		}
	}
	public double getWeight()
	{
		return this.weight;
	}
	
	public void setWeight(double w)
	{
		if(w >= 0 || w <= 2)  //sets weight minimum to 0 and maximum to 2
		{
			this.weight = w;
		}
	}
	public double getPrice()
	{
		return this.price;
	}
	
	public void setPrice(double p)
	{
		if(p>=0)     //sets price minimum to 0
		{
			this.price = p;
		}
	}
	
	public String toString()
	{
		return "Type:"+getName() + " "+
				"Weight:"+getWeight()+" "+ 
				"Price:"+getPrice();
	}
	
	public boolean equals(Apple a)
	{
		return a != null &&					//says all values of a and a2 need to be equal to be true
		this.name.equals(a.getName()) &&
		this.weight == a.getWeight() &&
		this.price == a.getPrice();
	}
}
