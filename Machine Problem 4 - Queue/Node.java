package mp4;

public class Node {
	int bYear;
	int yrAllowance;
	String fName;
	String lName;
	String gender;
	Node link;
	
	Node (String vfName, String vlName, String vgender, int vbYear, int vyrAllowance){
		fName = vfName;
		lName = vlName;
		gender = vgender;
		bYear = vbYear;
		yrAllowance = vyrAllowance;
		link = null;
	}
}
