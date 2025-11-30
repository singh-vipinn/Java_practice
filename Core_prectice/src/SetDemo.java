import java.util.HashSet;
import java.util.Iterator;

public class SetDemo {	

private static HashSet<Book> fewNubers;

public static void main(String[] args) {
	HashSet<Book> libary = new HashSet <Book>();
	Book b1 = new Book(101,"Let us c","Yashwant kaneker","BPB",10);
	Book b2 = new Book(102,"The class of java","Pravin jain","Oxford",5);
	Book b3 = new Book(103,"Concept of OOP","Bhushan trivedi","wiley",10);

	//add to set
	libary.add(b1);
	libary.add(b2);
	
	for (Book b:libary)
		System.out.println();
	
	Book b4 = new Book(103,"Concept of OOP","Bhushan trivedi","wiley",10);
	libary.add(b4);
	libary.add(b3);
	
	Iterator<Book> iter = libary.iterator();
	System.out.println("After adding object with same Daya");
	while(iter.hasNext()){
		Book b = iter.next();
		System.out.println(b);		
	}
	
	HashSet<Integer> fewNumbers = new HashSet <Integer>();
	fewNumbers.add(10);
	fewNumbers.add(10);
	fewNumbers.add(10);
	fewNumbers.add(10);
	
	for (int no:fewNumbers)
		System.out.println(no);
	}
}