package thousandJavaInterviewQuestions;

import java.util.Scanner;

public class ReverseString {
	
	public static void reversing(String str) {
		String empty="";
		char[] arr=str.toCharArray();
		for(int i=arr.length-1;i>=0;i--) {
			empty=empty+arr[i];
		}
		System.out.println("Reversed String is: "+empty);
	}
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the String you want to reverse: ");
		String str=scanner.nextLine();
		
		reversing(str);
	}

}
