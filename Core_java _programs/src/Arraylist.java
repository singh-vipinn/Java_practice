import java.util.HashSet;
import java.util.Iterator;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> list=new HashSet<String>();
		
	     list.add("Aakash");
	     list.add("vikash");
	     list.add("vinode");
	     list.add("Sushant");
	     list.add("India");
	     System.out.println(list);
	     list.remove("Australia");
	     System.out.println("Set after removing "
	                           + "Australia:" + list);
	     Iterator<String> itr=list.iterator();
	     while(itr.hasNext())
	     {
	    	 System.out.println(itr.next());
	     }
	}

}
