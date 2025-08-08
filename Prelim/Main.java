//Mohammad Namar M. Dimalotang
package prelim;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
        LinkedList theElem = new LinkedList();
        int number = 1;
        String c = "";
        
        do {
        for(int i = 0; i < 10; i++) {
        	int index = i+1;
    		System.out.print("Please enter 10 Random Number " + index + ": ");
    		number = input.nextInt();
    		theElem.insert(number);
        }
		theElem.sort(theElem.element);
		
		System.out.println();
		System.out.println("Do you wish to continue? (Y/N):  ");
		c = input.next();
        } while(c.equals("Y") || c.equals("y")); 
		 System.out.println("THANK YOU!");
	}
}