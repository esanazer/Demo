package java_programs;

import java.util.Scanner;

public class LargestOfThree {
	public static void maim(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first Number");
		int a = sc.nextInt();
		System.out.println("Enter the secound Number");
		int b = sc.nextInt();

		System.out.println("Enter the third Number");
		int c = sc.nextInt();
		if (a >= b && a >= c) {
			System.out.println("the largest number is" + a);
		} else if (b >= a && b >= c) {
			System.out.println("The largest number is " + b);

		} else {
			System.out.println("The largest number is" + c);
		}
		sc.close();

	}

}
