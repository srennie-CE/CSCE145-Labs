/*
 * Written by Sydney Rennie
 */
import java.util.Scanner;
public class Lab03 {

	public static void main(String[] args) {
		
		System.out.println("Welcome to the below average temperature tester!");
		System.out.println(); //puts a space in between the first two prints
		Scanner k = new Scanner(System.in);
		int counter = 10;  //sets the counter to 10 so it knows how many numbers
		

		double[] userNumbers = new double[10];
		double sum=0;
		
		for(int i=0; i<counter; i++) {
			System.out.println("Please enter the temperature for day"+(i+1));
			userNumbers[i]= k.nextDouble(); //allows for decimals
		}
		
		for (int i = 0; i < counter; i++) {
			sum+=userNumbers[i];   //the code to average the numbers
		}
		
		
		double average = sum/counter;
		
		System.out.println("The average temperature was"+" "+average);
		
		System.out.println("The days that were below average were");
		
		for(int i=0;i< counter; i++ ) {
			if(userNumbers[i]<average) //finds the ones that are below average 
			{
			System.out.println("Day"+" "+(i+1)+" "+"with"+" "+userNumbers[i]);
			}
		}
	}

}
