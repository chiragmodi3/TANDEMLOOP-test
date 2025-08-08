import java.util.Scanner;

public class Problem2 {
	public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int a = s1.nextInt();
        
      if(a>0) {
    	System.out.print("Numbers Are: "); 
        for (int i = 0; i < a; i++) {
            int num = 2 * i + 1; 
            if (i < a - 1) {
                System.out.print(num + ", ");
            } else {
                System.out.print(num);
            }
        }
       }
     else {
        	System.out.println("Number Cannot Be A Zero");
        }
    }
}
