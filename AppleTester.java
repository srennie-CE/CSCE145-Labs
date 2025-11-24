/*
 * Written by Sydney Rennie
 */
public class AppleTester {

	public static void main(String[] args) {
		
		System.out.println("Welcome to the apple tester");
		System.out.println();
		System.out.println("Creating a default apple");
		System.out.println("Printing the default apples value");
		Apple a = new Apple();
		System.out.println(a);
		
		System.out.println();
		System.out.println("Creating another apple");
		System.out.println("Setting the values to these valid values"
							+" "+"Red Delicious 1.27  1.98");
		System.out.println("Printing values for new apple");
		Apple a1 = new Apple("Red Delicious", 1.27, 1.98);
		System.out.println(a1);
		
		System.out.println();
		System.out.println("Creating new default apple");
		Apple a2 = new Apple();
		a2.setName("GrannySmith");
		a2.setWeight(1.6);
		a2.setPrice(1.45);
		System.out.println("Printing values for new apple should"
							+" "+ "not have changed from default");
		System.out.println(a2);
		
		System.out.println();
		System.out.println("Checking if first and last vales are the same");
		System.out.println(a.equals(a2));
	}

}
