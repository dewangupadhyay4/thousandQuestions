package thousandJavaInterviewQuestions;

import java.util.Scanner;

public class CountVowelsConsonents {
	
	public static void count(String string) {
		int vowels=0;
		int consonents=0;
		
		for(int i=0;i<string.length();i++) {
			char ch=string.charAt(i);
				if(ch >='a' && ch<='z') {
					if(ch=='a' || ch=='e' || ch=='i' || ch =='o' || ch=='u') {
						vowels++;
					}else {
						consonents++;
					}
				}
			}
			System.out.println("The count of vowels are: "+vowels);
			System.out.println("The count of consonents are: "+consonents);
		}
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the string: ");
		String str=scanner.nextLine();
		
		count(str);
	}

}
