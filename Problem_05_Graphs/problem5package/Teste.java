package problem5package; 

public class Teste { 
	public static void main(String[] args) { 
		Graph g=new Graph(4); 
		g.addEdge(0, 1); 
		g.addEdge(0, 2); 
		g.addEdge(1, 2); 
		g.addEdge(2, 3); 
		g.addEdge(0, 3); 
		g.removeEdge(0, 3); 
		System.out.println(g); 
		System.out.println(g.Offspring(0)); 
		System.out.println(g.breathfirst(0)); 
		System.out.println(g.BFS(0)); 
		System.out.println(g.depthfirst(0)); 
		System.out.println(g.DFS(0)); 
		System.out.println(g.Path(0,2)); 
		System.out.println(g.OrPath(0,2)); 
		System.out.println(g.Path(3,2)); 
		System.out.println(g.OrPath(3,2)); 
	}

} 
