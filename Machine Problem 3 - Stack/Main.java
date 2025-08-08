package mp3;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		PersonStack pStack = new PersonStack();
		Scanner input = new Scanner(System.in);
		String c = "";
		
		 do {
			 	System.out.println("Personal Information ");
				
				System.out.print("Enter First Name : ");
				String fName = input.next();
				
				System.out.print("Enter Last Name : ");
				String lName = input.next();
				
				System.out.print("Enter Gender : ");
				String gender = input.next();
				
				System.out.print("Enter Birth Year : ");
				int bYear = input.nextInt();
							
				System.out.print("Enter Monthly Allowance : ");
				int mAllowance = input.nextInt();
				
				pStack.push(fName, lName, gender, bYear, mAllowance);	
				
				System.out.println();
				System.out.println("Display: ");
				pStack.display();
				
				System.out.println("Do you wish to continue? (Y/N):  ");
				c = input.next();
	     
	    }while(c.equals("Y"));
	}
}

		
		