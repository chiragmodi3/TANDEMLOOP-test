import java.util.Scanner;

public class Problem1Main {
	public static void main(String[] args) {
		Scanner s1 = new Scanner(System.in);
		
		System.out.print("Enter 1st Number:");
		double a = s1.nextDouble();
		System.out.print("Enter 2nd Number:");
		double b = s1.nextDouble();
		System.out.print("Enter Type:");
		String typeop = s1.next();
		
		Problem1 p1 = new Problem1(a,b,typeop);
		
		switch(typeop.toLowerCase()) {
		case "addition": double addres = p1.addition(a,b);
						 System.out.println(a + " and " + b + " of " + typeop + " is: " + addres);
		break;
		
		case "subtraction": double subres = p1.subtraction(a,b);
		 					System.out.println(a + " and " + b + " of " + typeop + " is: " + subres);
		break;

		case "multiplication": double mulres = p1.multiplication(a,b);
		 					   System.out.println(a + " and " + b + " of " + typeop + " is: " + mulres);
		break;

		case "division": if(b>0) {
						 double divres = p1.division(a,b);
		 				 System.out.println(a + " and " + b + " of " + typeop + " is: " + divres);
						 }
						 else {
						    System.out.println("Cannot Divide By Zero");
						 }
		break;
		
		default:
			System.out.println("Invalid Operation");
		}
	}

}
