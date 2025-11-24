/*
 * Written By Sydney Rennie
 */
import java.util.Scanner; //allows user to input data
public class Lab02 {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in); 
		System.out.println("Welcome to the Triangle Maker! Enter the size of the triangle.");
		int userInput = k.nextInt();
		
		if(userInput<=0) 		//tells the computer that 0 and negatives wont work
		{
		System.out.println("Number is invalid!");
		}
		
		for(int i=1; i<=userInput; i++) //tells computer to go up from 1
		{
			for(int j=1; j<=i; j++) 
			{
				System.out.print(" * ");
			}
			System.out.println(" ");
		}
		for(int i=userInput-1; i>=1; i--) //tells computer to subtract 1 from userinput
		{ 
			for(int j=i; j>=1; j--) //tells computer to go down to 1 from userinput
			{
				System.out.print(" * ");
			}
			System.out.println(" ");
		}

	}

}