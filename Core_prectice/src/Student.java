import java.util.*;
public class Student extends ListinterfaceDemo {
	
	int rollNo;
	String name;
	
	public Student(int rollNo, String name) {
		this.rollNo= rollNo;
		this.name= name;
		
	}
	public String toString() {
		return rollNo + "-->"+name;
	} 
	public Student() {}
}




