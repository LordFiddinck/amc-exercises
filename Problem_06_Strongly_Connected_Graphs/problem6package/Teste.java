package problem6package; 

public class Teste { 
	public static void main(String[] args) { 
		Graph2 g=new Graph2(4); 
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
		System.out.println(g.cografo()); 
		System.out.println(g.stronglyconnected()); 
		System.out.println(g.Orstronglyconnected()); 
		System.out.println(g.OrOrstronglyconnected()); 
		System.out.println(g.SCC()); 
		g.addEdge(3, 1); 
		g.addEdge(3, 2); 
		System.out.println(g.SCC()); 
		g.addEdge(2, 1); 
		g.addEdge(3, 0); 
		g.addEdge(2, 0); 
		System.out.println(g); 
		System.out.println(g.stronglyconnected()); 
		System.out.println(g.Orstronglyconnected()); 
		System.out.println(g.OrOrstronglyconnected()); 
		System.out.println(g.SCC()); 
		System.out.println(g.OrSCC()); 
		System.out.println(g.shortestpath(0,3)); 
	} 
} 
