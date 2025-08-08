package mp2;

public class Linkedlist {
		public Node root;
		 
	    public void insert(int id) {
	        Node newNode = new Node();
	        newNode.iData = id;
	        if (root == null) {
	            root = newNode;
	        } else {
	            Node current = root;
	            Node parent;
	            while (true) {
	                parent = current;
	                if (id < current.iData) {
	                    current = current.leftChild;
	                    if (current == null) {
	                        parent.leftChild = newNode;
	                        return;
	                    }
	                } else {
	                    current = current.rightChild;
	                    if (current == null) {
	                        parent.rightChild = newNode;
	                        return;
	                    }
	                }
	            }
	        }
	    }
	    
	    public int count(Node current) {
	        if (current == null) {
	            return 0;
	        }
	        int visit = 1;
	        visit += count(current.leftChild) + count(current.rightChild);
	        return visit;
	    }
	 
	    public int sum(Node current) {
	        if (current == null) {
	            return 0;
	        }
	        int sum = 0;
	        sum += current.iData;
	        sum += sum(current.leftChild) + sum(current.rightChild);
	        return sum;
	    }
	 
	    public Node max() {
	        return max(root);
	    }
	 
	    private Node max(Node max) {
	        if (max.rightChild != null) {
	            max = max.rightChild;
	            return max(max);
	        } else {
	            return max;
	        }
	    }
	        
	        
	        public Node min() {
	            return min(root);
	        }
	     
	        private Node min(Node min) {
	            if (min.leftChild != null) {
	                min = min.leftChild;
	                return min(min);
	            } else {
	                return min;
	            }
	        }
	        
	        void sort(Node node) {
	        	 if (node == null)
	        		  return;

	        		  sort(node.leftChild);

	        		  System.out.print(node.iData + ", " + " ");

	        		  sort(node.rightChild);
	        		  }
	        	{
	}
	}

