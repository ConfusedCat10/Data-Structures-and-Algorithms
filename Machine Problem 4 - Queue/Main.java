//Mohammad Namar M. Dimalotang
package mp4;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		LinkedListQueue queue = new LinkedListQueue();
		Scanner input = new Scanner(System.in);
		String c = "";
		
		 do {
			 	System.out.println("Personal Information ");
			 	System.out.println();
				
				System.out.print("Enter First Name : ");
				String fName = input.next();
				
				System.out.print("Enter Last Name : ");
				String lName = input.next();
				
				System.out.print("Enter Gender : ");
				String gender = input.next();
				
				System.out.print("Enter Birth Year : ");
				int bYear = input.nextInt();
							
				System.out.print("Enter Annual Allowance : ");
				int yrAllowance = input.nextInt();
				
				queue.enqueue(fName, lName, gender, bYear, yrAllowance);	
				
				System.out.println();
				System.out.println("Display: ");
				queue.display();
				
				System.out.println("Do you wish to continue? (Y/N):  ");
				c = input.next();
	     
	    }while(c.equals("Y") || c.equals("y")); 
		 System.out.println("-- THANK YOU! --");
	}
}