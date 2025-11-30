package com.javatech.io.Collection_Framework;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
//import java.util.LinkedList;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

//import java.util.*;
//ArrayList
// public class Main {
//	 public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		List<String> list = new ArrayList<>();
//		
//		//adding the list
//		list.add("apple");
//		list.add("banana");
//		list.add("orange");
//		
//		//Iterating
//		System.out.println("use for-each loop");
//		for(String fruit: list) {
//			System.out.println(fruit);
//		}
//		
//		// Removing
//		list.remove("banana");
//		System.out.println("After removal" +list);
//		
//		//Random access
//		System.out.println("First element: "+ list.get(0));
//	}
	
//}

//Linked List

//class Main {
//	public static void main(String[] args) {
//		LinkedList<Integer> list = new LinkedList<>();
//		
//		list.add(10);
//		list.add(20);
//		list.addFirst(5);
//		list.addLast(25);
//		
//		System.out.println("LinkedList:" +list);
//		
//		list.removeFirst();
//		list.removeLast("After removals: " +list);
//	}
//}


//HashSet

//class Main {
//	public static void main(String[] args) {
//		Set<String> set = new HashSet<>();
//		
//		set.add("java");
//		set.add("python");
//		set.add("c++");
//		set.add("java");
//		
//		System.out.println("HashSet: " +set);
//		System.out.println("Contais java?: "+set.contains("java"));
//	}
//}

//TreeSet

//class Main {
//	public static void main(String[] args) {
//		TreeSet<Integer> set = new TreeSet<>();
//		
//		set.add(54);
//		set.add(20);
//		set.add(40);
//		set.add(10);
//		System.out.println("Sorted TreeSet:" +set);
//		System.out.println("First: " +set.first());
//		System.out.println("First: " +set.last());
//	}
//}


//HashMap

//class Main {
//	public static void main(String[] args) {
//		Map<Integer, String> map = new HashMap<>();
//		
//		map.put(1,"one");
//		map.put(1,"one");
//		map.put(1,"one");
//		
//		System.out.println("Value for the key 2:" +map.get(2));
//		
//		for(Map.Entry<Integer,String> entry :  map.entrySet()) {
//			System.out.println(entry.getKey()+" -> "+entry.getValue());
//		}
//		
//	}
//}
// PriorityQueue

//class Main {
//	public static void main(String[] args) {
//		PriorityQueue<Integer> pq = new PriorityQueue<>();
//		
//		pq.add(30);
//		pq.add(10);
//		pq.add(20);
//		
//		System.out.println("PriorityQueue: "+pq);
//		
//		while(!pq.isEmpty()) {
//			System.out.println("polled: " +pq.poll());
//		}
//	}
//}

// Stack(LIFO):-

//class Main {
//	public static void main(String[] args) {
//		Stack<String> stack = new Stack<>();
//		
//		stack.push("A");
//		stack.push("B");
//		stack.push("C");
//		
//		System.out.println("stack: "+stack);
//		
//		System.out.println("Popped: "+stack.pop());
//		System.out.println("peek: "+stack.peek());
//		System.out.println("Popped: "+stack.pop());
//		System.out.println("peek: "+stack.peek());
//		
//	}
//}

// Queue:(FIFO)
//class Main {
//	public static void main(String[] args) {
//		Queue<Integer> queue = new LinkedList<>();
//		
//		queue.add(1);
//		queue.add(2);
//		queue.add(3);
//		
//		System.out.println("Queue: " +queue);
//		System.out.println("Removed: " +queue.poll());
//		System.out.println("Removed: " +queue.peek());
//	}
//}

//public class Main {
//    public static void main(String[] args) {
//        Set<String> set = new LinkedHashSet<>();
//
//        set.add("Java");
//        set.add("Python");
//        set.add("C++");
//        set.add("Java"); // duplicate ignored
//
//        System.out.println("LinkedHashSet: " + set); // preserves insertion order
//    }
//}

// LinkedHashMap (Preserve Insertion Order for Key-Value):

//class Main {
//	public static void main(String[] args) {
//		Map<Integer, String> map = new LinkedHashMap<>();
//		
//		map.put(3, "three");
//		map.put(1, "one");
//		map.put(2, "two");
//		System.out.println("LinkedHashMap: "+map);
//		
//	}
//}

//TreeMap (Sorted Map by Keys):-
//public class Main {
//    public static void main(String[] args) {
//        TreeMap<Integer, String> map = new TreeMap<>();
//
//        map.put(3, "Three");
//        map.put(1, "One");
//        map.put(2, "Two");
//
//        System.out.println("TreeMap (Sorted): " + map);
//        System.out.println("First Entry: " + map.firstEntry());
//        System.out.println("Last Entry: " + map.lastEntry());
//    }
//}

//Deque (Double-Ended Queue):-
//public class Main {
//    public static void main(String[] args) {
//        Deque<String> dq = new ArrayDeque<>();
//
//        dq.addFirst("A");
//        dq.addLast("B");
//        dq.addLast("C");
//
//        System.out.println("Deque: " + dq);
//
//        dq.removeFirst(); // removes A
//        dq.removeLast();  // removes C
//
//        System.out.println("After removals: " + dq);
//    }
//}
//}
//Collections Utility Class
// class Main {
//	public static void main(String[] args) {
//		List<Integer> list = Arrays.asList(3,1,4,2);
//		
//		Collections.sort(list);
//		System.out.println("Sorted: "+list);
//		
//		Collections.reverse(list);
//		System.out.println("Reverse: "+list);
//		
//		System.out.println("Max: "+Collections.max(list));
//		System.out.println("Min: "+Collections.min(list));
//	}
//}
//Iterator & ListIterator:-

//class Main {
//	public static void main(String[] args) {
//		List<String> list = new ArrayList<>(Arrays.asList("A","B","C"));
//		
//		Iterator<String> it = list.iterator();
//		while(it.hasNext()) {
//			System.out.println("Forword: "+it.next());
//			
//		}
//		
//		ListIterator<String> lit = list.listIterator();
//		while(lit.hasNext()) {
//			System.out.println("Forword: "+lit.next());
//		}
//		
//		while(lit.hasPrevious()) {
//			System.out.println("Backword: "+lit.previous());
//		}
//	}
//}


//enum Days {MON, TUE, WED, THU, FRI, SAT, SUN}

//class Main {
//	public static void main(String[] args) {
//		EnumSet<Days> weekend = EnumSet.of(Days.SAT, Days.SUN);
//		
//		System.out.println("Weekend: "+weekend);
//	}
//}

//ConcurrentHashMap (Thread-safe Map):-

//class Main {
//	public static void main(String[] args) {
//		ConcurrentHashMap<Integer, String> cmap = new ConcurrentHashMap<>();
//		
//		cmap.put(1, "A");
//		cmap.put(2, "B");
//		System.out.println("ConcurrentHashMap: "+cmap);
//	}
//}

//CopyOnWriteArrayList:-

//class Main {
//	public static void main(String[] args) {
//		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
//		
//		list.add("A");
//		list.add("B");
//		
//		for(String s: list) {
//			System.out.println(s);
//		}
//	}
//}

//class Main {
//	public static void main(String[] args) {
//		HashMap<Integer, String> map = new HashMap<>();
//		
//		//adding key-value pairs
//		map.put(1, "java");
//		map.put(2, "python");
//		map.put(3, "c++");
//		map.put(4, "Go");
//		
//		//Accessing a value by key.
//		System.out.println("Value at key 2:"+map.get(2));
//		
//		System.out.println("Iterating using entry-set:");
//		for(Map.Entry<Integer,String> entry: map.entrySet()) {
//			System.out.println(entry.getKey()+"-> "+entry.getValue());
//		
//		}
//		
//		System.out.println("\nContains key 3?: " +map.containsKey(3));
//		System.out.println("contains value 'Go'? "+map.containsValue("Go"));
//		
//		//Removing a key
//		map.remove(4);
//		System.out.println("\nAfter removing key 4: " +map);
//	}
//}

//ii) Using forEach (java 8+ efficient way):-

class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 3);
        map.put("Banana", 5);
        map.put("Mango", 2);

        // Modern way with lambda
        map.forEach((key, value) -> 
            System.out.println("Fruit: " + key + ", Quantity: " + value)
        );
    }
}






