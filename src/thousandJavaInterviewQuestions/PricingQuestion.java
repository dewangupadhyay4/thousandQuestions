package thousandJavaInterviewQuestions;

import java.util.Scanner;

public class PricingQuestion {
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the weight: ");
		int weight=scanner.nextInt();
		
		int price=40;
		if(weight>500) {
			int extra=(weight-500+499)/500;
			price =price+extra*20;
		}
		System.out.println("Price = Rs "+price);
	}

}
