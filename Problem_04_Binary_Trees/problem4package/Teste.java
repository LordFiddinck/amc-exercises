package problem4package;

public class Teste {
	public static void main(String[] args) { 
		BinaryTree t=new BinaryTree(5,new BinaryTree(3,null,null),new BinaryTree(1,null,null)); 
		System.out.println(t); 
		System.out.println(t.getRoot()); 
		System.out.println(t.NodeNumber()); 
		System.out.println(t.presence(2)); 
		System.out.println(t.presence(3)); 
	}
}
