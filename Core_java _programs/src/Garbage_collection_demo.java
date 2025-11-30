
public class Garbage_collection_demo
{

	public void finalize(){System.out.println("This is the object of Garbage collectors:");}  
	 public static void main(String args[])
	 {  
		 Garbage_collection_demo s1=new Garbage_collection_demo();  
		 Garbage_collection_demo s2=new Garbage_collection_demo(); 
		 Garbage_collection_demo s3=new Garbage_collection_demo(); 
		 Garbage_collection_demo s4=new Garbage_collection_demo(); 
	  s1=null;  
	  s2=null;
	  s3=null;
	  s4=null;
	  
	  System.gc();  

	 }
}
