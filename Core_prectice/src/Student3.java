import java.util.*;
public class Student3 implements Comparable {
	
	int rollNo;
	String name;
	
	public int compareTo(Object O){
		Student3 s = (Student3) O;
		return name.compareTo(s.name);
	}
	
	public Student3(int rollNo,String name){
		this.rollNo = rollNo;
		this.name = name;
	}
	
	public Student3(){}
	
	public String toString(){
		return rollNo + "-->" + name;
	}
}
