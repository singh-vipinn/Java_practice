package com.javatech.io.LinkedList;
import java.util.*;

import org.w3c.dom.Node;
//Linked List:

//Linked List Implementation (Collection Freamwork)


//public class LL {
//	public static void main(String[] args) {
//			LinkedList<String> list = new LinkedList<>();
//			list.add("is");
//			list.add("a");
//			System.out.println(list);
//			list.addFirst("This");
//			list.addLast("List");
//			System.out.println(list);
//			
//			System.out.println(list.get(0));
//			System.out.println(list.size());
//			list.remove(3);
//			list.removeFirst();
//			list.removeLast();
//			
//			System.out.println(list);
//	}
//
//}


//Scratch Implementation (Important for beginner):

//class LL {
//
//    Node head;
//    private int size;
//
//    LL() {
//        size = 0;
//    }
//
//    // Node class
//    public class Node {
//        String data;
//        Node next;
//
//        Node(String data) {
//            this.data = data;
//            this.next = null;
//            size++;
//        }
//    }
//
//    // Add at the beginning
//    public void addFirst(String data) {
//        Node newNode = new Node(data);
//        newNode.next = head;
//        head = newNode;
//    }
//
//    // Add at the end
//    public void addLast(String data) {
//        Node newNode = new Node(data);
//
//        if (head == null) {
//            head = newNode;
//            return;
//        }
//
//        Node lastNode = head;
//        while (lastNode.next != null) {
//            lastNode = lastNode.next;
//        }
//        lastNode.next = newNode;
//    }
//
//    // Print the list
//    public void printList() {
//        Node currNode = head;
//
//        while (currNode != null) {
//            System.out.print(currNode.data + " -> ");
//            currNode = currNode.next;
//        }
//        System.out.println("null");
//    }
//
//    // Remove the first node
//    public void removeFirst() {
//        if (head == null) {
//            System.out.println("Empty list, nothing to delete");
//            return;
//        }
//        size--;
//        head = head.next; // correctly removes the first node
//    }
//
//    // Remove the last node
//    public void removeLast() {
//        if (head == null) {
//            System.out.println("Empty list, nothing to delete");
//            return;
//        }
//
//        size--;
//        if (head.next == null) {
//            head = null;
//            return;
//        }
//
//        Node currNode = head;
//        while (currNode.next.next != null) {
//            currNode = currNode.next;
//        }
//        currNode.next = null;
//    }
//
//    // Get the size of the list
//    public int getSize() {
//        return size;
//    }
//
//    // Main method to test
//    public static void main(String[] args) {
//        LL list = new LL();
//        list.addFirst("a");
//        list.addFirst("is");
//        list.addLast("list");
//        list.addFirst("this");
//
//        list.printList(); // this -> is -> a -> list -> null
//        System.out.println("Size: " + list.getSize());
//
//        list.removeFirst();
//        list.printList(); // is -> a -> list -> null
//
//        list.removeLast();
//        list.printList(); // is -> a -> null
//        System.out.println("Size: " + list.getSize());
//    }
//}
//Reverse a Linked List

//class LL {
//class Node {
//	int val;
//	Node next;
//	Node(int val) {
//		this.val=val;
//		
//	}
//	public class ReverseLinkedList {
//		public static Node reverse(Node head) {
//			Node prev=null, curr=head;
//			while(curr!=null) {
//				Node nextNode = curr.next;
//				
//				curr.next = prev;
//				prev=curr;
//				curr=nextNode;
//				
//			}
//			return prev;
//		}
//	}
//}
//}

//Merge Two Sorted Linked Lists:-

//class LL {
//	class Node {
//		int val;
//		Node next;
//		Node(int val) {
//			this.val=val;
//			this.next=null;
//		}
//	}
//	public class reverseList {
//	public static Node merge(Node l1, Node l2) {
//		Node dummy = new Node(-1);
//		Node tail = dummy;
//		
//		while(l1 != null && l2 != null) {
//			if(l1.val <= l2.val) {
//				tail.next = l1;
//				l1 = l1.next;
//			}else {
//				tail.next = l2;
//				l2 = l2.next;
//			}
//			tail = tail.next;
//		}
//		tail.next = (l1!=null) ? l1:l2;
//		return dummy.next;
//	}
//}

//Find the Middle of a Linked List
//class LL {
//	class Node {
//		Node next;
//		Node() {
//			this.next=null;
//		}
//	}
//	public static Node findMiddle(Node head) {
//		Node slow = head, fast = head;
//		while(fast !=null && fast.next!=null) {
//			slow = slow.next;
//			fast=fast.next.next;
//		}
//		return slow;
//	}
//}

//Detect a Cycle in a Linked List
//class LL {
//	class Node {
//		Node next;
//		Node() {
//			this.next=null;
//		}
//	}
//	public static boolean hasCycle(Node head) {
//		Node slow=head, fast = head;
//		while(fast!=null && fast.next!=null) {
//			slow = slow.next;
//			fast = fast.next.next;
//			if(slow==fast) return true;
//		}
//		return false;
//	}
//}

//Nth Node from the End
//class LL {
//	class Node {
//		Node next;
//		Node() {
//			this.next=null;
//		}
//	}
//	public static Node getFromEnd(Node head, int n) {
//		Node fast =head, slow=head;
//		for(int i=0; i<n; i++) {
//			if(fast==null) return null;
//			fast=fast.next;
//		}
//		while(fast!=null) {
//			slow=slow.next;
//			fast=fast.next;
//		}
//		return slow;
//	}
//}
// Implementation of Linked List..

//class LL{
//public class ListNode {
//	public int val;
//	ListNode next;
//	public ListNode(int val) {
//		this.val=val;
//		this.next=null;
//	}
//}
//public static void main(String[] args) {
// create the 3 nodes
//	ListNode l1 = new ListNode(4);
//	ListNode l2 = new ListNode(8);
//	ListNode l3 = new ListNode(15);
//	
// Link the nodes
//	l1.next=l2;
//	l2.next=l3;
//	l3.next=null;
//	traverse the nodes/ print the values
//	ListNode ptr = l1;
//	while(ptr !=null) {
//		System.out.println(ptr.val+" ");
//		ptr=ptr.next;
//	}
//}
//}

//Traversing a Linked List:-

//public void traverseALinkedList(ListNode head) {
//	ListNode temp= head;
//	
//	while(temp !=null) {
//		System.out.println(temp.val+" ")
//		temp=temp.next;
//	}
//}

//Inserting at the Beginning

//public ListNode insertAtBeginning(ListNode head, int val) {
//	ListNode newNode = new ListNode(val);
//	newNode.next = head;
//	head = newNode;
//	return head;
//}

//Inserting at the Beginning

//public ListNode insertAtBeginning(ListNode head, int val) {
//	
//	ListNode newNode = new ListNode(val);
//	
//	ListNode ptr = head;
//	while(ptr.next !=null) {
//		ptr = ptr.next;
//		
//		ptr.next = newNode;
//		return head;
//	}
//}

//Inserting in the Middle
//
//	public ListNode insertAtBeginning(ListNode head, int val, int pos) {
//
//	ListNode newNode = new ListNode(val);
//
//	ListNode ptr= head;
//
//	for(int i=0; i<pos; i++) {
//	ptr= ptr.next;
//	
//	newNode.next = ptr.next;
//	ptr.next = newNode;
//	
//	return head;
//}
//}



//Delete the First Node

//public ListNode deleteAtFirst(ListNode head) {
//	head = head.next;
//	return head;
//}
//}

//Delete the Last Node

//public ListNode deleteAtLast(ListNode head) {
//	ListNode ptr = head;
//	while(ptr.next.next != null) {
//		ptr = ptr.next;
//		ptr.next = null;
//		return head;
//	}
//}

//Delete the Middle Node

//public ListNode deleteFromMiddle(ListNode head, int pos) {
//	
//
//	ListNode ptr= head;
//	for(int i=0; i<pos-1; i++) {
//		ptr = ptr.next;
//	}
//	
//	ListNode delNode = ptr.next;
//	
//	ListNode nextNode = delNode.next;
//	ptr.next = nextNode;
//	return head;
//}

// Merge Two Sorted Lists:

//class LL{
//	public ListNode mergeTwoList(ListNode l1, ListNode l2) {
//		ListNode returnNode = new ListNode(Integer.MIN_VALUE);
//		
//		ListNode headNode = returnNode;
//		
//		while(l1 !=null && l2 !=null) {
//			if(l1.val <= ll2.val) {
//				returnNode.next = l1;
//				l1=l1.next;
//			} else {
//				returnNode.Next = l2;
//				l2=l2.next;
//			}
//			returnNode = returnNode.next;
//		}
//		if(l1==null) {
//			returnNode.next =l2;
//		} else if {
//			returnNode.next =l1;
//		}
//		return headNode.next;
//	}
//}

//Reverse a LinkedList without extra space:

//class LL {
//	class ListNode{
//		ListNode next;
//		ListNode() {
//			this.next=null;
//		}
//		
//	}
//	ListNode reverseWithoutExtraSpace(ListNode head) {
//		if(head == null) {
//			return null;
//		}
//		if(head.next==null) {
//			return head;
//		}
//		
//		ListNode prevNode = null;
//		ListNode currNode = head;
//		
//		while(currNode!=null) {
//			ListNode nextNode = currNode.next;
//			currNode.next = prevNode;
//			prevNode=currNode;
//			currNode = nextNode;
//		}
//		head = prevNode;
//		return head;
//	}
//}


//Print in Reverse using stack but using extra space o(n):
//class LL {
//	
//void reverseUsingStack(ListNode head) {
//	Stack<Integer> valStack  = new Stack<>();
//	
//	while(head !=null) {
//		valStack.push(head.val);
//		head=head.next;
//	}
//	while(!valStack.isEmpty()) {
//		System.out.println(valStack.pop());
//	}
//}
//}

//ii) using recursion

//class LL{
//	void reverseUsingRecursion(ListNode head) {
//		// terminating condition.
//		if(head.next == null) {
//			return;
//		}
//		//Recursive call.
//		reverseUsingRecursion(head.next);
//		//Actuaaly print the val
//		System.out.println(head.val);
//	}
//}

// Remove Duplicates from a sorted Linked List:-

//class LL{
//public void ListNode removeDuplicate(ListNode head) {
//	
//	ListNode prev = head;
//	ListNode temp = prev.next;
//	
//	while(temp != null) {
//		if(temp.val == prev.val) {
//			temp=temp.next;
//			continue;
//		}
//		perv.next = temp;
//		prev = temp;
//		temp = temp.next;
//	}
//	prev.next = null;
//	return head;
//}
//}

//Implementation of Dubbly linked List:-

//Node l1 = new Node(4);
//Node l2 = new Node(8);
//Node l3 = new Node(15);
//
//// link the nodes.
//l1.next = l2;
//l2.prev = l1;
//
//l2.next = l3;
//l3.prev = l2;
////Iterate from beginning
//Node temp = l1;
//while(temp != null) {
//	System.out.println(temp.val+" ");
//	temp = temp.next;
//}
//
//temp = l3;
//while(temp != null) {
//	System.out.println(temp.val+" ");
//	temp = temp.prev;
//}

//Traversing from beginning

//public void traverseFromBeginning(Node anyNode) {
//    // Step 1: Move to the head of the list
//    Node head = anyNode;
//    while (head.prev != null) {
//        head = head.prev;
//    }
//
//    // Step 2: Traverse forward from head
//    Node current = head;
//    while (current != null) {
//        System.out.println(current.val + " ");
//        current = current.next;
//    }
//}

// Traversing From the End

//public void traverseFromEnd(Node anyNode) {
//    // Step 1: Move to the tail (last node)
//    Node tail = anyNode;
//    while (tail.next != null) {
//        tail = tail.next;
//    }
//
//    // Step 2: Traverse backward from tail to head
//    Node current = tail;
//    while (current != null) {
//        System.out.println(current.val);
//        current = current.prev;
//    }
//}

































