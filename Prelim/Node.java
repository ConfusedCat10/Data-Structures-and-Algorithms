package prelim;

public class Node {
	int item;                   
	Node leftNode;     
	Node rightNode;   

	public Node(int item) {
		this.item = item;
	}
	public String toString() {
		return String.valueOf(item);
	}

}


