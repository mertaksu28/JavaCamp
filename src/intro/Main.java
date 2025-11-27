package intro;

public class Main {

	public static void main(String[] args) {
		// Don't repeat yourself
		double numberfirst = 3.6;

		int numberSecond = 5;

		String name = "Mert";

		System.out.println(name);

		if (numberfirst < numberSecond) {
			System.out.println("Bigger Number : " + numberSecond);
		} else {
			System.out.println("Less number : " + numberfirst);
		}

		// The data that is repeated on the screen is stored in arrays.

		Integer[] numbers = { 1, 2, 3, 4, 5 };

		for (Integer number : numbers) {
			System.out.println(number);
		}

		// Primitive Data Type

		int number1 = 10;
		int number2 = 20;
		number1 = number2;
		number2 = 20;
		System.out.println(number1); // 20

		// Reference Data Type
		int[] numbers2 = { 1, 2, 3, 4, 5 };
		int[] numbers3 = { 10, 20, 30 };
		numbers2 = numbers3;
		numbers3[0] = 100;
		System.out.println(numbers2[0]);

		// ---------------------------
		//exceptional situation
		//The value of textual data types(String) is stored as a character array in the background.
		//This is working like a primitive data type
		
		String city1 = "New York";
		String city2 = "Miami";
		city1 = city2;
		city2 = "Orlando";
		System.out.println(city1);
	}

}
