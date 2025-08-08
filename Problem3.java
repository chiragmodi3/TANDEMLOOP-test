import java.util.Scanner;

public class Problem3 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int a = sc.nextInt();
        
        if(a>0) {
        System.out.print("Numbers Are: ");
        int num = (a % 2 == 0) ? a - 1 : a; 
        int b = 1;

        for (int i = 1; i <= num; i++) {
            if (i < num) {
                System.out.print(b + ", "); 
            } else {
                System.out.print(b);
            }
            b += 2;
         }
        }
        else {
        	System.out.println("Number Cannot Be A Zero");
        }

        sc.close();
    }
}
