package mp3;

public class Node {
	int bYear;
	int mAllowance;
	String fName;
	String lName;
	String gender;
	Node link;
	
	Node (String vfName, String vlName, String vgender, int vbYear, int vmAllowance){
		fName = vfName;
		lName = vlName;
		gender = vgender;
		bYear = vbYear;
		mAllowance = vmAllowance;
		link = null;
	}
}

