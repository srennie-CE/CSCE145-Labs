/*
 * Written by Sydney Rennie
 */
import java.util.Scanner;
public class Lab01 {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		System.out.println("What is your Zodiac? Enter your birthday -- Month followed by Day as numbers.");
		int a = k.nextInt();
		int b = k.nextInt();
		System.out.println(a+" "+b+" ");
		
		if (a < 1 || a > 12)
		{
			System.out.println("Month is invalid!");
		}
		else if ((a == 4 || a == 6 || a == 9 || a == 11) && (b < 1 || b>30))
		{
			System.out.println("Day is invalid!");
			a = 0;
		}
		else if ((a == 1 || a == 3 || a ==5 || a== 7 || a == 8 || a == 10 ||a == 12) && (b<1 || b>31))
		{	
			System.out.println("Day is invalid!");
			a = 0;
		}
		else if ((a == 2) && (b<1 || b>29))
		{
			System.out.println("Day is invalid!");
			a = 0;
		}
		else if (a == 1 && b>=20 || a == 2 && b<=18) //days for Aquarius
		{
			System.out.println("Aquarius");
		}
		else if (a == 2 && b>=19 || a == 3 && b<=20) //days for Pisces
		{
			System.out.println("Pisces");
		}
		else if (a == 12 && b>=22 || a == 1 && b<=19) //days for Capricorn
		{
			System.out.println("Capricorn");
		}
		else if (a == 11 && b>=22 || a == 12 && b<=21) //days for Sagittarius
		{
			System.out.println("Sagittarius");
		}
		else if (a == 10 && b>=23 || a == 11 && b<=21) //days for Scorpio
		{
			System.out.println("Scorpio");
		}
		else if (a == 9 && b>=23 || a == 10 && b<=22) //days for Libra
		{
			System.out.println("Libra");
		}
		else if (a == 8 && b>=23 || a == 9 && b<=22) //days for Virgo
		{
			System.out.println("Virgo");
		}
		else if (a == 7 && b>=23 || a == 8 && b<=22) //days for Leo
		{
			System.out.println("Leo");
		}
		else if (a == 6 && b>=21 || a == 7 && b<=22) //days for Cancer
		{
			System.out.println("Cancer");
		}
		else if (a == 5 && b>=21 || a == 6 && b<=20) //days for Gemini
		{
			System.out.println("Gemini");
		}
		else if (a == 4 && b>=20 || a == 5 && b<=20) //days for Taurus
		{
			System.out.println("Taurus");
		}
		else if (a == 3 && b>=21 || a == 4 && b<=19) //days for Aries
		{
			System.out.println("Aries");
		}
		else
		{
			
		}
		}
}
		

	

