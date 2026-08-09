package problem3package2;

public class List { 
	private int len; 
	private ListNode first; 
	
	public List() { 
		len=0; 
		first=null; 
	} 
	
	public int getlen() { 
		return len; 
	} 
	
	public void chaoticinsert(int v) { 
		ListNode n=new ListNode(v); 
		n.next=first; 
		first=n; 
		len++; 
	} 
	
	public String toString() { 
		String s="{"; 
		ListNode helper=first; 
		while(helper!=null) { 
			s+=helper.value; 
			if(helper.next!=null) s+=","; 
			helper=helper.next; 
		} 
		s+="}"; 
		return s; 
	} 
	
	public void insert(int v) { 
		if (first==null||first.value>=v) chaoticinsert(v); 
		else { 
			ListNode helper=first; 
			while (helper.next!=null && helper.next.value<v) { 
				helper=helper.next; 
			} 
			ListNode a= new ListNode(v); 
			a.next=helper.next; 
			helper.next=a; 
		} 
		len++; 
	} 
	
	public boolean empty() { 
		return len==0; 	
	} 
	
	public boolean presence(int v) { 
		ListNode helper=first; 
		while(helper!=null && helper.value!=v) { 
			helper=helper.next; 
		} 
		if(helper==null) return false; 
		return helper.value==v; 
	}
} 
