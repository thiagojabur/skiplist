import java.util.*;

public class SkipList<E extends Comparable<E>> extends AbstractSet<E> {
	private SkipListNode<E> head;
	private int maxLevel;
	private int size;

	private static final double PROBABILITY = 0.5;

	public SkipList() {
		size = 0;
		maxLevel = 0;
		head = new SkipListNode<E>(null);
		head.nextNodes.add(null); 
	}

	public SkipListNode getHead() {
		return head;
	}

	
	// retorna falso se já está na skip list
	public boolean add(E e) {
		if(contains(e)) return false;
		size++;
		// número randomico de 0 até nível máximo +1 
		int level = 0; 
		while (Math.random() < PROBABILITY)
			level++;
		while(level > maxLevel) { // should only happen once
			head.nextNodes.add(null);
			maxLevel++;
		}
		SkipListNode newNode = new SkipListNode<E>(e);
		SkipListNode current = head;
		do {
			current = findNext(e,current,level);
			newNode.nextNodes.add(0,current.nextNodes.get(level));
			current.nextNodes.set(level,newNode);
		} while (level-- > 0);
		return true;
	}

	// Retorna o nó com valor <= e
	private SkipListNode find(E e) {
		return find(e,head,maxLevel);
	}

	private SkipListNode find(E e, SkipListNode current, int level) {
		do {
			current = findNext(e,current,level);
		} while(level-- > 0);
		return current;
	}

	private SkipListNode findNext(E e, SkipListNode current, int level) {
		SkipListNode next = (SkipListNode)current.nextNodes.get(level);
		while(next != null) {
			E value = (E)next.getValue();
			if(lessThan(e,value)) // e < value
				break;
			current = next;
			next = (SkipListNode)current.nextNodes.get(level);
		}
		return current;
	}

	public int size() {
		return size;
	}

	public boolean contains(Object o) {
		E e = (E)o;
		SkipListNode node = find(e);
		return node != null &&
				node.getValue() != null &&
				equalTo((E)node.getValue(),e);
	}

	public Iterator<E> iterator() {
		return new SkipListIterator(this);
	}

	/******************************************************************************
	 * Funções utilitárias                                                           *
	 ******************************************************************************/

	private boolean lessThan(E a, E b) {
		return a.compareTo(b) < 0;
	}

	private boolean equalTo(E a, E b) {
		return a.compareTo(b) == 0;
	}

	private boolean greaterThan(E a, E b) {
		return a.compareTo(b) > 0;
	}

	
	public static void main(String[] args) {
		SkipList testList = new SkipList<Integer>();
		System.out.println(testList);
		testList.add(4);
		System.out.println(testList);
		testList.add(1);
		System.out.println(testList);
		testList.add(2);
		testList.add(10);
		testList.add(29);
		testList.add(20);
		
		System.out.println(testList);
		System.out.println("Procurando 19: ");
		System.out.println(testList.find(19));
		System.out.println("Número de itens da skiplist: " + testList.size());
		System.out.println("Número de níveis da skiplist: " + testList.maxLevel);

	}

	public String toString() {
		String s = "SkipList: ";
		for(Object o : this)
			s += o + ", ";
		return s.substring(0,s.length()-2);
	}
}
