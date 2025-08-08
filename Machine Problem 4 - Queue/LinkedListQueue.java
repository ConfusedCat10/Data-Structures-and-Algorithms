package mp4;

public class LinkedListQueue {
	public Node front = null;
	public Node rear = null;
	int queueSize = 0;
	
	public boolean isEmpty()  
	 {  
	 return (queueSize == 0);  
	 }  
	
	public void enqueue (String vfName, String vlName, String vgender, int vbYear, int vyrAllowance) {
		 Node newNode = new Node(vfName, vlName, vgender, vbYear, vyrAllowance);
		 if (isEmpty()) {
				front = newNode;
				front.link = null;
				rear = front;
			} else {
				rear.link = newNode;
				rear = newNode;				
			}
			queueSize++;
		}
	
	public void display () {
		Node current = front;
		while (current!=null) {
			if (current.gender.equals ("Male") || current.gender.equals ("male") || current.gender.equals ("m") || current.gender.equals ("M")) {
			System.out.print("Mr. " + current.fName+" " + current.lName +", " + current.gender +", " + current.bYear +", " + current.yrAllowance + "\n");
			}
			if (current.gender.equals ("Female") || current.gender.equals ("female") || current.gender.equals ("f") || current.gender.equals ("F")) {
				System.out.print("Ms. " + current.fName+" " + current.lName +", " + current.gender +", " + current.bYear +", " + current.yrAllowance + "\n");
			}
			current = current.link;
		} 
		System.out.println();
	}
	
	
	
}
