package mp2;
import java.util.Scanner;
public class Main {
	 
	    public static void main(String[] args) {
	    	Scanner input = new Scanner (System.in);
	        Linkedlist theList = new Linkedlist();
	        int number = 1;
	        
	        for(int i = 0; i < 50; i++) {
	        	int index = i+1;
	    		System.out.print("Enter 50 Random Number " + index + ": ");
	    		number = input.nextInt();
	    		if (number == 0) break;
				if(i < 0);
	    		theList.insert(number);
	        }
	        System.out.println("Here is the sum of the elements: " + theList.sum(theList.root));
	        System.out.println("Here is the largest number in the elements: " + theList.max().iData);
	        System.out.println("Here is the smallest number in the elements: " + theList.min().iData);
	        System.out.println("Here is the display of the sorted elements: ");
			theList.sort(theList.root);
	    }
}