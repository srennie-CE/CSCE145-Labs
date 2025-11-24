/*
 * Written By Sydney Rennie
 */
public class Bicycle {
	private String make;
	private Wheel frontwheel;
	private Wheel backwheel;
	private Frame frame;
	
	
	public Bicycle()  //sets the default values for the bicycle
	{
		setMake("none");
		setFrontWheel(new Wheel(16,1));
		setBackWheel(new Wheel(16,1));
		setFrame(new Frame(18.5,"Diamond"));
		}
	
	public Bicycle(String make, Wheel frontwheel, Wheel backwheel, Frame frame)
	{
		setMake(make);
		setFrontWheel(frontwheel);
		setBackWheel(backwheel);
		setFrame(frame);
	}
	
	public String getMake()
	{
		return this.make;
	}
	
	public void setMake(String m)
	{
		if(m != null) //says that the make of the bicycle can't be null
		{
		this.make = m;
		}
		else
		{
			this.make = "None";
		}
	}
	
	public Wheel getFrontWheel()
	{
		return this.frontwheel;
	}
	
	public void setFrontWheel(Wheel frontwheel)
	{
		this.frontwheel = frontwheel;
	}
	
	public Wheel getBackWheel()
	{
		return this.backwheel;
	}
	
	public void setBackWheel(Wheel backwheel)
	{
		this.backwheel = backwheel;
	}
	
	public Frame getFrame()
	{
		return this.frame;
	}
	
	public void setFrame(Frame frame)
	{
		this.frame = frame;
	}
	
	public String toString()
	{
		return "[Bicycle] Make:"+getMake() + " "+
				"Front Wheel:"+getFrontWheel()+ " "+
				"Back Wheel:"+getBackWheel()+" "+
				"Frame:"+getFrame();
	}
	
	public boolean equals(Bicycle a)
	{
		return a != null &&		
				this.toString().equalsIgnoreCase(a.toString());
	}
}
