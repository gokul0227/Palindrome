package Palindrome;
import java.util.Scanner;
public class StringPalindrome {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter String : ");
		String orgString = scanner.next();
		char [] ch = orgString.toCharArray();
		int i = 0,j=ch.length -1;
		String newString = "";
		while(i < j) {
			char temp = ch[i];
			ch[i] = ch[j];
			ch[j] = temp;
			i++;
			j--;
		}
		scanner.close();
		for(char val : ch) {
			newString+=val;
		}
		if(orgString.equals(newString)) {
			System.out.println("Given String is Palindrome");
		}
		else {
			System.out.println("Given String is not a Palindrome");
		}
	}
}
