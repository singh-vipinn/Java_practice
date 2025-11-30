import java.util.*;
public class Student1 implements Comparable {
	 
	int rollNo;
	String name;
	
	public Student1(int i, String string) {
		
	}

	public int compareTo(Object O){
		Student1 s = (Student1) O;
		//return name.compareTo(s.name);
		if (this.rollNo == s.rollNo)
			return 0;
		else if (this.rollNo < s.rollNo)
			return -1;
		else
			return 1;
	}
	
	public void Student1(int rollNo, String name){
		this.rollNo = rollNo;
		this.name = name;
	}
	
	public String toString(){
		return rollNo + "-->" + name;
	}
}


