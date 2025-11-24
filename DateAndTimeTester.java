/*
 * Written by Sydney Rennie
 */
import java.util.Scanner;
public class DateAndTimeTester {

	private String userInput = " ";

	public void run() 
	{
		Scanner k = new Scanner(System.in);
		System.out.println("Enter a date and time (MM/DD hh:mm) and I will determine if it is valid");
		userInput = k.nextLine();
		String response = " ";

		while(true)
		{
			if(isValid(userInput))
			{
				System.out.println("The date and time is valid!");
			}
			else
			{
				System.out.println("The date and time is not valid!");
			}
			System.out.println("Would you like to exit? Type quit to exit or press [ENTER] to continue");
			response = k.nextLine();
			if(response.equalsIgnoreCase("Quit"))  
			{
				System.out.println("Goodbye!");
				break;  //breaks the loop
			}
		}
	}

	public boolean isValid(String input)
	{	
		String [] dateTime = input.split(" ");
		return isValidDate(dateTime[0]) && isValidTime(dateTime[1]);
	}

	public boolean isValidDate(String date)
	{
		String [] MonthDay = date.split("/"); //allows for the / between month and day
		int month = getMonth(date);
		int day = getDay(date);
		return month > 0 && month < 13 && day <= daysInMonth(month);
		
	}

	public boolean isValidTime(String time)
	{
		String [] HourMinute = time.split(":"); //allows for : between hour and minute
		int hour = getHour(time);
		int minute = getMinute(time);
		return hour > -1 || hour > 12 && minute < 59; //gives max hours and min
	}
	
	public int daysInMonth(int month)
	{
		int [] daysInMonth = {31, 28, 31, 30, 31, 31, 30, 31, 30, 31, 30, 31};
		return daysInMonth[month-1];
	}

	public int getMonth(String date)
	{	
		String [] MonthDay = date.split("/");
		return Integer.parseInt(MonthDay[0]);
	}
	
	public int getDay(String date)
	{
		String [] MonthDay = date.split("/");
		return Integer.parseInt(MonthDay[1]);
	}
	
	public int getHour(String time)
	{
		String [] HourMinute = time.split(":");
		return Integer.parseInt(HourMinute[0]); //allows for the int and string to switch
	}
	
	public int getMinute(String time)
	{
		String [] HourMinute = time.split(":");
		return Integer.parseInt(HourMinute[1]);
	}

}
