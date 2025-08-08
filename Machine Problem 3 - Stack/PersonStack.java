package mp3;

public class PersonStack {
	Node top;
	Node bottom;
	int size = 0;
	
	void push (String vfName, String vlName, String vgender, int vbYear, int vmAllowance) {
		Node newNode = new Node(vfName, vlName, vgender, vbYear, vmAllowance);
		if (top == null) {
			top = newNode;
			top.link = null;
			bottom = top;
		} else {
			bottom.link = newNode;
			bottom = newNode;				
		}
		size++;
	}
	
	void display() {
		Node current = top;
		while (current!=null) {
			System.out.print(current.fName+", " + current.lName +", " + current.gender +", " + current.bYear +", " + current.mAllowance + "\n");
			current=current.link;
		}
		System.out.println();
	}
	
}