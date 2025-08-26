package Palindrome;
import java.util.Scanner;
public class IntegerPalindrome {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter Integer : ");
		int num = scanner.nextInt();
		int orgNumber = num;
		int newNumber = 0;
		while(num != 0) {
			newNumber = newNumber * 10 + num % 10;
			num/=10;
		}
		scanner.close();
		if(orgNumber == newNumber) {
			System.out.println("Given Integer is Palindrome");
		}
		else {
			System.out.println("Given Intege is not a Palindrome");
		}
	}
}
