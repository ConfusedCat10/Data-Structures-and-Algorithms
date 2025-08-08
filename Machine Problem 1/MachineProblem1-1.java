//Mohammad Namar M. Dimalotang
package mp1;
import java.util.Scanner;
public class MachineProblem1 {

	public static void main(String[] args) {
		
		int number[] = new int[50];
		int sentinel = 0 ;
		int n;
		int next;
		n = -1;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Input 50 integers (enter 0 to stop): ");
		next = sc.nextInt();
		
		while (next != sentinel) {
			n = n + 1;
			number[n]=next;
			next=sc.nextInt();
		}

		int count = 0;
		int sum = 0;
		int largest = number[0];
		int smallest = number[0];
		
		System.out.print("Sorted list in Ascending Order: ");
		for(int i = 0; i < number.length; i++) {
		for(int j = i; j < number.length; j++) {
		if(number[i] > number[j]) {
		count = number[i];
		number[i] = number[j];
		number[j] = count;
				}
			}
		}
		for(int i = 0; i < number.length; i++) {
		System.out.print(number[i] + " ");
		}
		System.out.println();

		System.out.print("Sum of the list: ");
		for(int i = 1; i < number.length; i++) {
		sum = sum + number[i];
		}
		System.out.print(sum);
		System.out.println();

		System.out.print("Largest number on the list: ");
		for(int i = 0; i < number.length; i++) {
		if(largest < number[i]) {
		largest = number[i];
			}
		}
		System.out.print(largest);
		System.out.println();

		System.out.print("Smallest number on the list: ");
		for(int i = 0; i < number.length; i++) {
		if(smallest == 0) break;
		if (smallest < 0);
		else number[i] = smallest;
		}
		System.out.print(smallest);
		}

	}