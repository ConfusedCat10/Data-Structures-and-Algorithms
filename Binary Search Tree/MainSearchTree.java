//Mohammad Namar M. Dimalotang
package mp6;
import java.util.Random;
import java.util.Scanner;

public class MainSearchTree {

	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
	        System.out.println("<== Binary Search Tree ==>");
	        Scanner input = new Scanner(System.in);
	        Random rand = new Random();
	        int elements = 20;
	        for (int i = 0; i < elements; i++)
	            bst.insert(Math.abs(rand.nextInt(50)));
	        System.out.println("Please Enter An Integer Element to Search: ");
	        System.out.println("Here is the Search Result : " + bst.search(input.nextInt()));
	        System.out.print("\nPost order : ");
	        bst.postorder();
	        System.out.print("\nPre order  : ");
	        bst.preorder();
	        System.out.print("\nIn order   : ");
	        bst.inorder();
	        input.close();
	    }
	}
