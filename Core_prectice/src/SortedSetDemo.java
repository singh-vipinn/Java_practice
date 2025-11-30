import java.util.TreeSet;

public class SortedSetDemo {

	public static void main(String[] args) {
		
		TreeSet<Student1> college = new TreeSet<Student1>();
		Student1 s1 = new Student1(101,"Reeta");
		Student1 s2 = new Student1(102,"Seeta");
		Student1 s3 = new Student1(103,"Neeta");
		Student1 s4 = new Student1(104,"Meeta");
		Student1 s5 = new Student1(105,"Ariha");
		
		college.add(s3);
		college.add(s1);
		college.add(s5);
		
		System.out.println(college);
		
		college.add(s4);
		college.add(s2);
		System.out.println("After adding two Student1");
		System.out.println(college);

		
		/*TreeSet<Integer> ts1 = new TreeSet<Integer>();
		ts1.add(40);
		ts1.add(60);
		ts1.add(20);
		ts1.add(70);
		ts1.add(10);
		
		System.out.println(ts1);
		
		ts1.add(50);
		ts1.add(45);
		ts1.add(45);

		System.out.println("After Adding 50 and 45");

		System.out.println(ts1);
		
		TreeSet<Integer> header = (TreeSet<Integer>) ts1.headSet(45);
		System.out.println("Printing Header");

		System.out.println(header);
		
		TreeSet<Integer> trailor = (TreeSet<Integer>) ts1.tailSet(45);
		System.out.println("Printing Trailor");

		System.out.println(trailor);
		
		System.out.println("Printing First");

		System.out.println(ts1.first());
		
		System.out.println("Printing Last");
		System.out.println(ts1.last());*/
	}
}
