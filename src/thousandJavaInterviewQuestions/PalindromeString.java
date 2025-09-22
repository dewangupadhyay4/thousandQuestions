package thousandJavaInterviewQuestions;

import java.util.Scanner;

public class PalindromeString {

	public static void palindrome(String string) {
		String reversed="";
		char[] arr=string.toCharArray();
		for(int i=arr.length-1;i>=0;i--) {
			reversed=reversed+arr[i];
		}
		if(string.equals(reversed)) {
			System.out.println("Given String is palindrome");
		}else {
			System.out.println("Given String not is palindrome");
		}
	}
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the string to check whether it is palindrome or not: ");
		String str=scanner.nextLine();
		
		palindrome(str);
	}
}
