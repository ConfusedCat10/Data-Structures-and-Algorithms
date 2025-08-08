package prelim;

public class LinkedList {
	public Node element;
	private int size = 0;
	 
    public void insert(int value) {
        Node newNode = new Node(value);
        newNode.item = value;
        if (element == null) {
            element = newNode;
        } else {
            Node current = element;
            Node parent;
            while (true) {
                parent = current;
                if (value < current.item) {
                    current = current.leftNode;
                    if (current == null) {
                        parent.leftNode = newNode;
                        return;
                    }
                } else {
                    current = current.rightNode;
                    if (current == null) {
                        parent.rightNode = newNode;
                        return;
                    }
                }
            }
        }
    }
    
    public int size() {
		return size;
	}

    public boolean isEmpty() {
		return size == 0;
	}
	
    void sort(Node node) {
   	 if (node == null)
   		  return;

   		  sort(node.leftNode);

   		  System.out.print(node.item + ", " + " ");

   		  sort(node.rightNode);
   		  }
   	{
}
}

	


	
	


