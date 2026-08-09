package problem4package;

public class TreeNode { 
	int key; 
	BinaryTree left,right; 
	
	public TreeNode(int k,BinaryTree l, BinaryTree r) { 
		left=l; 
		right=r; 
		key=k; 
	} 
	
	public String toString() { 
		String r= "{ "+key+" , "; 
		if(left!=null) r+=left.toString(); 
		r+=" , "; 
		if(right!=null) r+=right.toString(); 
		r+=" }"; 
		return r; 
	} 
	
} 