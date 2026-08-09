import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


class TreeNode {
	int key;
	TreeNode left, right;
	public TreeNode(int key, TreeNode left, TreeNode right) {
		super();
		this.key = key;
		this.left = left;
		this.right = right;
	}
	@Override
	public String toString() {
		return "[" + key + (left!= null ? ", " + left:"")+ (right!= null ? ", " + right : "")+"]";
	}
	
	
}

public class BinaryTree {
	TreeNode root;
	
	
	public static int INF = Integer.MAX_VALUE;

	
	@Override
	public String toString() {
		return "" + root;
	}


	public BinaryTree(TreeNode root) {
		super();
		this.root = root;
	}
	
	public BinaryTree(int key, TreeNode left, TreeNode right) {
		super();
		this.root = new TreeNode(key,left,right);
	}


	public TreeNode getRoot() {
		return root;
	}
	
	public int nodeNumber() {
		return nodeNumber(root);
	}
	

	private int nodeNumber(TreeNode node) {
		return node == null ? 0 : 1+nodeNumber(node.left)+nodeNumber(node.right);
	}
	
	public boolean memberQ(int key) {
		return memberQ(root,key);
	}
	

	private boolean memberQ(TreeNode node, int key) {
		return node != null && (node.key == key || memberQ(node.left,key) || memberQ(node.right,key));
	}
	
	
	/* VERSAO RECURSIVA DA DFS */
	public int[] DFSr() {
		int r[] = new int[nodeNumber()];
		DFSr(root,r,0);
		return r;
	}

	private int DFSr(TreeNode node, int[] r, int i) {
		if(node != null) {
			r[i++] = node.key;
			i = DFSr(node.left, r,i);
			i = DFSr(node.right,r,i);
		}
		return i;
	}
	/* FIM */


	public int[] DFS() {
		int r[] = new int[nodeNumber()];
		int discover_order = 0;
		Stack<TreeNode> s = new Stack<TreeNode>();
		s.add(root);
		while(! s.empty() ) {
			TreeNode explore = s.pop();
			if (explore != null) {
				r[discover_order++] = explore.key;
				s.add(explore.right);
				s.add(explore.left);
			}
		}
		return r;
	}
	
	public int[] BFS() {
		int r[] = new int[nodeNumber()];
		int discover_order = 0;
		Queue<TreeNode> s = new LinkedList<TreeNode>();
		s.add(root);
		while(! s.isEmpty() ) {
			TreeNode explore = s.remove();
			if (explore != null) {
				r[discover_order++] = explore.key;
				s.add(explore.left);
				s.add(explore.right);
			}
		}
		return r;
	}
	
	public boolean searchTreeQ() {
		return searchTreeQ(root);
	}
	
	private int maxNode(TreeNode node) {
		if(node == null)
			return -INF;
		return Math.max(node.key, Math.max(maxNode(node.left), maxNode(node.right)));
	}

	private boolean searchTreeQ(TreeNode node) {
		if(node == null)
			return true;
		int max_left = -INF, max_right = INF;
		if(node.left != null)
			max_left = maxNode(node.left);
		if(node.right != null)
			max_right = maxNode(node.right);
		return max_left <= node.key    && 
			   node.key < max_right    &&
			   searchTreeQ(node.left)  && 
			   searchTreeQ(node.right);
	}
	
	public void insert(int k) {
		root = insert(root,k);
	}


	private TreeNode insert(TreeNode node, int k) {
		if(node == null)
			node = new TreeNode(k,null,null);
		else if(k <= node.key)
			node.left  = insert(node.left,k);
		else
			node.right = insert(node.right,k);
		return node;
	}
	
	public int depth() {
		return depth(root);
	}

	private int depth(TreeNode node) {
		return node == null ? 0 : 1 + Math.max(depth(node.left), depth(node.right));
	}
	
	public boolean balancedQ() {
		return balancedQ(root);
	}

	private boolean balancedQ(TreeNode node) {
		if (node == null)
			return true;
		return Math.abs(depth(node.left)-depth(node.right)) <= 2 && 
				balancedQ(node.left) && 
				balancedQ(node.right);
	}


	public static void main(String[] args) {
		TreeNode t1  = new TreeNode(0, null, null);
		TreeNode t2  = new TreeNode(3, null, null);
		TreeNode t3  = new TreeNode(6, null, null);
		TreeNode t4  = new TreeNode(1, t1, t2);
		BinaryTree t = new BinaryTree(4,t4,t3);
		System.out.println(t);
		System.out.println(t.nodeNumber());
		int v[] = {0,1,2,3,4,5,6,7};
		for (int i : v) 
			System.out.println(t.memberQ(i));
		System.out.println(Arrays.toString(t.DFS()));
		System.out.println(Arrays.toString(t.DFSr()));
		System.out.println(Arrays.toString(t.BFS()));
		System.out.println(t.searchTreeQ());
		
		BinaryTree tS = new BinaryTree(null);
		tS.insert(3);
		System.out.println(tS);
		for (int i : v)
			tS.insert(i);
		System.out.println(tS);
		System.out.println(tS.depth());
		System.out.println(tS.balancedQ());
		System.out.println(t.balancedQ());
	}

}
