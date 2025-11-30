import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapDemo {

	public static void main(String[] args) 
	{
			Student2 s1 = new Student2(101,"Sonal");
			Student2 s2 = new Student2(102,"Parth");
			Student2 s3 = new Student2(103,"Prarthana");
			Student2  s4 = new Student2 (104,"Sandeepta");
			
			TreeMap<Integer,Student2> college = new TreeMap<Integer, Student2>();
			college.put(3,s3);
			college.put(2,s2);
			college.put(1,s1);
			
			for(int i=0;i<college.size();i++){
				Student2 s;
				s = college.get(i+1);
				System.out.println(s);
			}
			//Set college_keys = college.keySet();
			
			System.out.println("All The Keys are:" + college.keySet());
			System.out.println("All the Values are:" + college.values());
			
			college.put(4,s4);
			
			System.out.println(college);
			System.out.println("TailMap: " + college.tailMap(2));
			Set<Map.Entry<Integer,Student2>> entries_college = college.entrySet();
			
			Iterator<Map.Entry<Integer,Student2>> iter = entries_college.iterator();
			
			while(iter.hasNext()){
				Map.Entry<Integer, Student2> kvpair = iter.next();
				Integer iKey = kvpair.getKey();
				Student2 s = kvpair.getValue();
				System.out.println(iKey + "-----" + s);
			}
			System.out.println("Is Map Empty? " + college.isEmpty());
		}
}


