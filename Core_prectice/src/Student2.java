
public class Student2 {

	int rollNo;
	String name;
	
	public Student2(int rollNo, String name){
		this.rollNo = rollNo;
		this.name = name;
	}
	
	public Student2(){}
	
	public String toString(){
		return rollNo + "-->" + name;
	}
}
