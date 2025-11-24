/*
 * Written by Sydney Rennie
 */
import java.util.Scanner;

public class Lab04 {

	public static void print(String s)
	{
		System.out.println(s);
	}

	public static void main(String[] args) {

		Scanner k = new Scanner(System.in);

		print("Welcome to the matrix adder program!");
		print("Please enter the length and width of the first matrix");

		int rowA = k.nextInt();
		int colA = k.nextInt();

		int[][] twoDimArray1 = new int[rowA][colA];

		for(int i=0; i<twoDimArray1.length; i++)
		{
			for (int j=0; j<twoDimArray1.length; j++)
			{
				print("Enter value at index" + i + " "  + j);
				twoDimArray1[i][j] = k.nextInt();     //allows the user to say length and width

			}

		}
		print("Please enter the length and width of the second matrix");
		int rowB = k.nextInt();
		int colB = k.nextInt();
		int[][] twoDimArray2 = new int[rowB][colB];

		for(int i=0; i<twoDimArray2.length; i++)
		{
			for (int j=0; j<twoDimArray2.length; j++)
			{
				print("Enter value at index" + i+ " " +j);
				int number=k.nextInt();                  // allows for the matrices numbers to print
				twoDimArray2[i][j] = number;
			}

		}
		if(rowA != rowB || colA != colB)
		{
			print("Invalid Dimensions.These cannot be added");
			System.exit(0);								//terminates the running code
		}
		
		int[][] twoDimArray3 = new int[rowA][colA];    //creates a matrix for the sum to held
		for(int i=0; i<twoDimArray1.length; i++)
		{
			for (int j=0; j<twoDimArray1[0].length; j++)
			{

				twoDimArray3[i][j] = twoDimArray1[i][j]+twoDimArray2[i][j]; //adds the two matrices
				System.out.print(twoDimArray1[i][j]);
				System.out.print('+');
				System.out.print(twoDimArray2[i][j]);
				System.out.print('=');
				System.out.print(twoDimArray3[i][j]);
				System.out.println();
			}
		}
	}
}