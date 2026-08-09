package package_list;

import java.util.Iterator;

import javax.management.RuntimeErrorException;

class ListNode {
	int      value;
	ListNode next;
	public ListNode(int value, ListNode next) {
		super();
		this.value = value;
		this.next = next;
	}
	@Override
	public String toString() {
		return "" + value + (next != null ? ", " + next : " ");
	}


}

public class List {
	int      len;
	ListNode first;
	public List() {
		super();
		this.len   = 0;
		this.first = null;
	}
	public int getLen() {
		return len;
	}

	public boolean emptyQ() {
		return this.getLen()==0;
	}

	public void acrescenta(int value) {
		this.first = new ListNode(value, this.first);
		this.len++;
	}

	public void acrescentaOrd(int value) {
		if (this.getLen() == 0 || this.first.value >= value)
			this.first = new ListNode(value, this.first);
		else {
			ListNode it = this.first, it_next = it.next;
			while (it_next != null && it_next.value < value) {
				it      = it_next;
				it_next = it_next.next;
			}
			if(it_next == null) {
				it_next = new ListNode(value, it_next);
			}
			else
				it_next = new ListNode(value, it_next);
			it.next = it_next;
		}
		this.len++;
	}

	public boolean memberQ(int k) {
		for (ListNode it = this.first; it!=null; it = it.next) 
			if(it.value == k)
				return true;
		return false;
	}

	public int first() {
		if(this.getLen()==0)
			throw new RuntimeException("Erro: lista vazia");
		return this.first.value;
	}

	public int last() {
		if(this.getLen()==0)
			throw new RuntimeException("Erro: lista vazia");
		ListNode it;
		for (it = this.first; it.next!=null; it = it.next);
		return it.value;
	}

	public void remove(int k) {
		if(this.getLen() != 0) {
			if(first() == k) {
				this.first = this.first.next;
				this.len--;
			} else {
				ListNode it;
				for (it = this.first; it.next!=null; it = it.next)
					if(it.next.value == k) {
						it.next = it.next.next;
						this.len--;
						return;
					}
			}
		}
	}

	public void erase() {
		this.len   = 0;
		this.first = null;
	}

	public List intersection(List l) {
		List r = new List();
		while(!l.emptyQ()) {
			if(this.memberQ(l.first()))
				r.acrescenta(l.first());
			this.remove(l.first());
			l.remove(l.first());
		}
		return r;	
	}

	public List union(List l) {
		while(!l.emptyQ()) {
			this.acrescenta(l.first());
			l.remove(l.first());
		}
		return this;	
	}

	@Override
	public String toString() {
		return "[" + len + ", [" + first + "]]";
	}

	public static void main(String[] args) {
		List l = new List();
		int vals[] = {2,5,1,0,9,7,5};
		for (int i : vals) 
			l.acrescentaOrd(i);
		System.out.println(l);
		System.out.println(l.first());
		System.out.println(l.last());
		int erase[] = {-3,0,2,5,9,12};
		for (int i : erase) {
			l.remove(i);
			System.out.println(l);
		}

	}


}
