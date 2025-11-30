import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {

	public static void main(String[] args) 
	{
		
		SortedMap<Student3,Integer> sm = new TreeMap<>();
		Student3 s1 = new Student3(101,"Rupal");
		Student3 s2 = new Student3(102,"Nancy");
		Student3 s3 = new Student3(103,"Akshay");
		Student3 s4 = new Student3(104,"Parth");
		Student3 s5 = new Student3(105,"Stuti");
		sm.put(s1,45);
		sm.put(s2,43);
		sm.put(s3,49);
		sm.put(s4,43);
		sm.put(s5,42);
		
		System.out.println(sm);
		
		/*System.out.println("Tail Elements:" + sm.tailMap("Pooja"));
		System.out.println("Head Elements:" + sm.headMap("Pooja"));
		System.out.println("The First Key is:" + sm.firstKey());
		System.out.println("The last Key is:" + sm.lastKey());	*/
	}		
}


