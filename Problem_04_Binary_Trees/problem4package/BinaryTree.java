package problem4package;

import java.util.Stack; 
import java.util.Queue; 
import java.util.LinkedList; 
import java.util.ArrayList; 

public class BinaryTree { 
	TreeNode root; 
	
	public BinaryTree() { 
		root=null; 
	} 
	
	public BinaryTree(int k, BinaryTree l, BinaryTree r) { 
		root=new TreeNode(k,l,r); 
	} 
	
	public String toString() { 
		if (root==null) return "{ }"; 
		return root.toString(); 
	} 
	
	public int NodeNumber() { 
		int r=1; 
		if (root==null) return 0; 
		if (root.left!=null) r+=root.left.NodeNumber(); 
		if (root.right!=null) r+=root.right.NodeNumber(); 
		return r; 
	} 
	
	public int getRoot() { 
		if(root==null) return -1; 
		return root.key; 
	} 
	
	public boolean presence(int k) { 
		boolean r=false; 
		if (root==null) return false; 
		if (root.key==k) return true; 
		if (root.left!=null && !r) { 
			r=root.left.presence(k); 
		} 
		if (root.right!=null && !r) { 
			// FIX: was "root.left.presence(k)", so the right subtree was never actually checked
			r=root.right.presence(k); 
		} 
		return r; 
	} 
	
	public ArrayList<Integer> depthfirst() { 
		ArrayList<Integer> r= new ArrayList<Integer>(); 
		Stack<TreeNode> s= new Stack<TreeNode>(); 
		TreeNode topo; 
		// FIX: the root was never pushed onto the stack, so this loop used to run 0 times
		s.push(root); 
		while(!s.isEmpty()) { 
			topo=s.pop(); 
			if(topo!=null) { 
				r.add(topo.key); 
				if(topo.right!=null) s.push(topo.right.root); 
				if(topo.left!=null) s.push(topo.left.root); 
			} 
		} 
		return r; 
	} 
	
	public ArrayList<Integer> breathfirst() { 
		ArrayList<Integer> r= new ArrayList<Integer>(); 
		Queue<TreeNode> q= new LinkedList<TreeNode>(); 
		TreeNode first; 
		q.add(root); 
		while(!q.isEmpty()) { 
			first=q.remove(); 
			if(first!=null) { 
				r.add(first.key); 
				if(first.right!=null) q.add(first.right.root); 
				if(first.left!=null) q.add(first.left.root); 
			} 
		}
		return r; 
	}
} 
