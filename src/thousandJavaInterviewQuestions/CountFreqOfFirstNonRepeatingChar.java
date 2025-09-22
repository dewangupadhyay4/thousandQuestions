package thousandJavaInterviewQuestions;

import java.util.Scanner;

public class CountFreqOfFirstNonRepeatingChar {
	
	public static char frequency(String str) {
		int[] ch=new int[256];
		
		for(int i=0;i<str.length();i++) {
			ch[str.charAt(i)]++;
		}
		for(int i=0;i<str.length();i++) {
			if(ch[str.charAt(i)]==1) {
				return str.charAt(i);
			}
		}
		return '\0';
	}
	
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the string: ");
		String str=scanner.nextLine();
		
		char f=frequency(str);
		if(f != '\0') {
			System.out.println("The first non repeating char is: "+f);
		}else {
			System.out.println();
		}
	}

}
