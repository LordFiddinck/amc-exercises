package grafo;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {
	int dim;
	boolean ma[][];
	
	
	
	
	public Graph(int dim) {
		this.dim = dim;
		ma = new boolean[dim][dim];
	}

	public int getDim() {
		return dim;
	}

	@Override
	public String toString() {
		String s = "";
		s += this.dim+"\n";
		for (boolean[] bs : ma) 
			s += Arrays.toString(bs)+"\n";
		return s;
	}
	
	public void addEdge(int o, int d) {
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim)
			ma[o][d] = true;
		else
			throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}
	
	public boolean edgeQ(int o, int d) {
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim)
			return ma[o][d];
		else
			throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}
	
	public void removeEdge(int o, int d) {
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim)
			ma[o][d] = false;
		else
			throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}
	
	public LinkedList<Integer> offspring(int o) {
		if (0 <= o && o < this.dim) {
			LinkedList<Integer> r = new LinkedList<Integer>();
			for (int i = 0; i < ma.length; i++) 
				if (ma[o][i])
					r.add(i);	
			return r;
		}
		throw new RuntimeException("Erro: o tem de estar entre 0 e "+(this.dim-1));
	}
	
	public LinkedList<Integer> BFS(int o) {
		// pesquisa em largura (usar fila)
		if (0 <= o && o < this.dim) {
			LinkedList<Integer> r   = new LinkedList<Integer>();
			Queue<Integer> to_visit = new LinkedList<Integer>();
			boolean visited[]       = new boolean[this.dim]; // nao repetir nos visto (evitar ficar em ciclo)
			to_visit.add(o);
			while(!to_visit.isEmpty()) {
				int first = to_visit.poll();
				if (!visited[first]) {
					r.add(first);
					visited[first] = true;
					to_visit.addAll(offspring(first));
				}
			}	
			return r;
		}
		throw new RuntimeException("Erro: o tem de estar entre 0 e "+(this.dim-1));
	}
	
	
	// menos eficiente, mas mais compacto
	public LinkedList<Integer> BFS2(int o) {
		// pesquisa em largura (usar fila)
		if (0 <= o && o < this.dim) {
			LinkedList<Integer> r   = new LinkedList<Integer>();
			Queue<Integer> to_visit = new LinkedList<Integer>();
			to_visit.add(o);
			while(!to_visit.isEmpty()) {
				int first = to_visit.poll();
				if (!r.contains(first)) {
					r.add(first);
					to_visit.addAll(offspring(first));
				}
			}	
			return r;
		}
		throw new RuntimeException("Erro: o tem de estar entre 0 e "+(this.dim-1));
	}
	
	

	public LinkedList<Integer> DFS(int o) {
		// pesquisa em Profundidade (usar Pilha)
		if (0 <= o && o < this.dim) {
			LinkedList<Integer> r   = new LinkedList<Integer>();
			Stack<Integer> to_visit = new Stack<Integer>();
			boolean visited[]       = new boolean[this.dim];
			to_visit.add(o);
			while(!to_visit.isEmpty()) {
				int first = to_visit.pop();
				if (!visited[first]) {
					r.add(first);
					visited[first] = true;
					LinkedList<Integer> off = offspring(first);
					for (int i = off.size()-1; i >=0 ; i--) 
						to_visit.add(off.get(i));
				}
			}	
			return r;
		}
		throw new RuntimeException("Erro: o tem de estar entre 0 e "+(this.dim-1));
	}
	
	
	// versao simples mas menos eficiente
	public boolean pathQ2(int o, int d) {
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim) 
			return BFS(o).contains(d);
		throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}

	
	public boolean pathQ(int o, int d) {
		// pesquisa em Profundidade (usar Pilha)
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim) {
			LinkedList<Integer> r   = new LinkedList<Integer>();
			Stack<Integer> to_visit = new Stack<Integer>();
			boolean visited[]       = new boolean[this.dim];
			to_visit.add(o);
			while(!to_visit.isEmpty()) {
				int first = to_visit.pop();
				if(first == d)
					return true;
				if (!visited[first]) {
					r.add(first);
					visited[first] = true;
					LinkedList<Integer> off = offspring(first);
					// inverter a order dos filhos, pois em pilha o ultimo sera o primeiro
					for (int i = off.size()-1; i >=0 ; i--) 
						to_visit.add(off.get(i));
				}
			}	
			return false;
		}
		throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}
	
	
	/** AULA 6 **/
	
	public Graph coGrafo() {
		Graph co = new Graph(dim);
		for (int i = 0; i < dim; i++) 
			for (int j = 0; j < dim; j++) 
				if (edgeQ(i,j))
					co.addEdge(j, i);
		return co;
	}
	
	public boolean stronglyConnectedQ() {
		return BFS(0).size() == dim && 
				coGrafo().BFS(0).size() == dim;
	}
	
	public int[] SCC() {
		int [] sccs = new int[dim];
		int i = 1;
		int v = 0;
		Graph co = coGrafo();
		while (v < sccs.length) {
			LinkedList<Integer> aux = BFS(v);
			aux.retainAll(co.BFS(v));
			for (int u : aux) 
				sccs[u] = i;
			for (v = 0; v < sccs.length && sccs[v]!=0; v++);
			i++;
		}
		return sccs;
	}
	
	
	
	public LinkedList<Integer> shortestPath(int o, int d) {
		// pesquisa em largura (usar fila)
		if (0 <= o && o < this.dim && 0 <= d && d < this.dim) {
			boolean found = false;
			LinkedList<Integer> r   = new LinkedList<Integer>();
			Queue<Integer> to_visit = new LinkedList<Integer>();
			int parent[] = new int[dim];
			for (int i = 0; i < parent.length; parent[i++] = -1);
			boolean visited[]       = new boolean[this.dim]; // nao repetir nos visto (evitar ficar em ciclo)
			to_visit.add(o);
			while(!to_visit.isEmpty() && !found) {
				int first = to_visit.poll();
				if (first == d)
					found = true;
				else {
					if (!visited[first]) {
						r.add(first);
						visited[first] = true;
						for (int u : offspring(first)) {
							to_visit.add(u);
							if (parent[u] == -1)
								parent[u] = first; 
						}	
					}
				}
			}	
			LinkedList<Integer> path = new LinkedList<Integer>();
			//System.out.println("pais: "+Arrays.toString(parent));
			if (found) {
				path.add(d);
				int u = parent[d];
				while(u != o) {
					path.addFirst(u);
					u = parent[u];
				}
				path.addFirst(o);
			}
			return path;
		}
		throw new RuntimeException("Erro: o e d tem de estar entre 0 e "+(this.dim-1));
	}
	
	
	
	
	
	public static void main(String[] args) {
		Graph g = new Graph(6);
		int edges[][] = {{4,3},{3,2},{0,1},{0,3},{0,5},{2,1},{2,3},{2,4},{4,4},{4,5},{5,4}};;
			//{{0, 1}, {0, 3}, {0, 4}, {1, 4}, {2, 3}, {3, 4}, {4, 0}, {4, 1}, {4, 2}, {4, 3}};
		for (int[] edge : edges) 
			g.addEdge(edge[0], edge[1]);
		System.out.println(g);
		System.out.println(g.offspring(0));
		System.out.println(g.BFS(0));
		System.out.println(g.BFS(4));
		System.out.println(g.BFS2(4));
		
		System.out.println(g.DFS(4));
		System.out.println(g.pathQ(2, 0));
		System.out.println(g.pathQ(0, 4));

		System.out.println(g.stronglyConnectedQ());
		System.out.println(Arrays.toString(g.SCC()));
		System.out.println(g.shortestPath(2,5));

	}

}

