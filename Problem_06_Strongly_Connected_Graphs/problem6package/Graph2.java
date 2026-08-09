package problem6package; 

import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.LinkedList; 
import java.util.Queue; 
import java.util.Stack; 

public class Graph2 { 
	
	int dim; 
	int[][] MA; 
	
	public Graph2(int d) { 
		dim=d; 
		MA=new int[dim][dim]; 
	} 
	
	public int Getter() { 
		return dim; 
	} 
	
	public String toString() { 
		return "{d="+dim+" , "+Arrays.deepToString(MA)+"}"; 
	}
	
	public void addEdge(int o, int f) { 
		if (o>=0 && o<dim && f>=0 && f<dim) { 
			MA[o][f]=1; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		} 
	} 
	
	public void removeEdge(int o, int f) { 
		if (o>=0 && o<dim && f>=0 && f<dim) { 
			MA[o][f]=0; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		} 
	} 
	
	public boolean presence(int o, int f) { 
		if (o>=0 && o<dim && f>=0 && f<dim) { 
			return MA[o][f]==1; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		} 
	} 
	
	public ArrayList<Integer> Offspring(int o) { 
		int d=0; 
		ArrayList<Integer> r= new ArrayList<Integer>(); 
		if (o>=0 && o<dim) { 
			while (d<dim) { 
				if (MA[o][d]==1) { 
					r.add(d); 
				} 
				d++; 
			} 
		} 
		return r; 
	} 
	
	public ArrayList<Integer> breathfirst(int o) { 
		ArrayList<Integer> r= new ArrayList<Integer>(); 
		Queue<Integer> q= new LinkedList<Integer>(); 
		if (o>=0 && o<dim) { 
			q.add(o); 
			while (!q.isEmpty()) { 
				o=q.remove(); 
					int d=0; 
					while (d<this.Offspring(o).size()) { 
						if (!r.contains(this.Offspring(o).get(d))) { 
							q.add(this.Offspring(o).get(d)); 
							r.add(this.Offspring(o).get(d)); 
						} 
						d++; 
					} 
				} 
		} 
		return r; 
	} 
	
	public ArrayList<Integer> depthfirst(int f) { 
		ArrayList<Integer> r= new ArrayList<Integer>(); 
		Stack<Integer> q= new Stack<Integer>(); 
		q.push(f); 
		while (!q.isEmpty()) { 
			int o=q.pop();
			if (o!=f) { 
				r.add(o); 
			} 
			if (o>=0 && o<dim) { 
				int d=0; 
				while (d<this.Offspring(o).size()) { 
					if (!r.contains(this.Offspring(o).get(d))) { 
						q.push(this.Offspring(o).get(d)); 
					} 
					d++; 
				} 
			} 
		} 
		return r; 
	} 
	
	public LinkedList<Integer> BFS(int o) { 
		if (o>=0 && o<dim) { 
			LinkedList<Integer> r= new LinkedList<Integer>(); 
			Queue<Integer> q= new LinkedList<Integer>(); 
			boolean[] seen=new boolean [dim]; 
			q.add(o); 
			seen[o]=true; 
			while (!q.isEmpty()) { 
				int a=q.remove(); 
				r.add(a); 
				for(int i:Offspring(a)) { 
					if (!seen[i]) { 
						seen[i]=true; 
						q.add(i); 
					}
				}
			} 
			return r; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		}
	} 
	
	public ArrayList<Integer> DFS(int o) { 
		if (o>=0 && o<dim) { 
			ArrayList<Integer> r= new ArrayList<Integer>(); 
			Stack<Integer> q= new Stack<Integer>(); 
			boolean[] seen=new boolean [dim]; 
			q.push(o); 
			seen[o]=true; 
			while (!q.isEmpty()) { 
				int a=q.pop(); 
				r.add(a); 
				for(int i:Offspring(a)) { 
					if (!seen[i]) { 
						seen[i]=true; 
						q.push(i); 
					}
				}
			} 
			return r; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		} 
	} 
	
	public boolean Path(int o, int d) { 
		if (o>=0 && o<dim && d>=0 && d<dim) { 
			Stack<Integer> q= new Stack<Integer>(); 
			boolean[] seen=new boolean [dim]; 
			q.push(o); 
			seen[o]=true; 
			while (!q.isEmpty() && !seen[d]) { 
				int a=q.pop(); 
				for(int i:Offspring(a)) { 
					if (!seen[i]) { 
						seen[i]=true; 
						q.push(i); 
					}
				}
			} 
			return seen[d]; 
		} 
		return false; 
	} 
	
	public boolean OrPath(int o, int d) { 
		if (o>=0 && o<dim && d>=0 && d<dim) { 
			Stack<Integer> q= new Stack<Integer>(); 
			boolean[] seen=new boolean [dim]; 
			q.push(o); 
			seen[o]=true; 
			while (!q.isEmpty()) { 
				int a=q.pop(); 
				if(a==d) return true; 
				for(int i:Offspring(a)) { 
					if (!seen[i]) { 
						seen[i]=true; 
						q.push(i); 
					}
				}
			} 
			return false; 
		} 
		else throw new AssertionError("wrong"); 	
	} 
	
	public Graph2 cografo() { 
		Graph2 g=new Graph2(dim); 
		int c=0; 
		for (int[] i:MA) { 
			int d=0; 
			for (int j:i) { 
				if (j==1) { 
					g.addEdge(d, c); 
				} 
				d++; 
			} 
			c++; 
		} 
		return g; 
	} 
	
	public boolean stronglyconnected() { 
		Graph2 g=this.cografo(); 
		int o=0; 
		for (int i=1;i<dim;i++) { 
			if (!OrPath(o,i)||!g.OrPath(o,i)) return false; 
		} 
		return true; 
	} 
	public boolean BFS2(int o) { 
		if (o>=0 && o<dim) { 
			Queue<Integer> q= new LinkedList<Integer>(); 
			boolean[] seen=new boolean [dim]; 
			q.add(o); 
			seen[o]=true; 
			while (!q.isEmpty()) { 
				int a=q.remove(); 
				for(int i:Offspring(a)) { 
					if (!seen[i]) { 
						seen[i]=true; 
						q.add(i); 
					}
				}
			} 
			for (boolean check:seen) { 
				if (!check) return false; 
			}
			return true; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		}
	} 
	public boolean Orstronglyconnected() { 
		Graph2 g=this.cografo(); 
		return BFS2(0) && g.BFS2(0); 
	} 
	
	public boolean OrOrstronglyconnected() { 
		return BFS(0).size()==dim && cografo().BFS(0).size()==dim; 
	} 
	
	public String SCC() { 
		int[] r=new int [dim]; 
		int id=0; 
		for (int i=0; i<dim; i++) { 
			if (r[i]==0) { 
				id++; 
				LinkedList<Integer> a=BFS(i); 
				a.retainAll(cografo().BFS(i)); 
				for (int u:a) { 
					r[u]=id; 
				} 
			} 
		} 
		String s="["; 
		for (int e:r) { 
			s+=" "+e+" "; 
		} 
		return s+"]"; 
	} 
	
	public String OrSCC() { 
		int[] r=new int [dim]; 
		int id=1; 
		int novis=0; 
		int cnode=0; 
		while (novis<dim) { 
			LinkedList<Integer> a=BFS(cnode); 
			LinkedList<Integer> b=cografo().BFS(cnode); 
			a.retainAll(b); 
				for (int u:a) { 
					r[u]=id; 
					novis++; 
				} 
				id++; 
				for(cnode=cnode+1;cnode<dim && r[cnode]!=0;cnode++);  
		} 
		String s="["; 
		for (int e:r) { 
			s+=" "+e+" "; 
		} 
		return s+"]"; 
	} 
	
	public LinkedList<Integer> shortestpath(int o,int d) { 
		if (o>=0 && o<dim && o>=0 && o<dim) { 
			LinkedList<Integer> r= new LinkedList<Integer>(); 
			Queue<Integer> q= new LinkedList<Integer>(); 
			int[] parents=new int[dim]; 
			for (int c=0; c<dim;c++) parents[c]=-1; 
			boolean [] seen=new boolean[dim]; 
			boolean found=false; 
			q.add(o); 
			seen[o]=true; 
			while (!q.isEmpty() && !found) { 
				int a=q.remove(); 
				if (a==d) found=true; 
				else { 
					for(int i:Offspring(a)) { 
						if (!seen[i]) { 
							parents[i]=a; 
							seen[i]=true; 
							q.add(i); 
						} 
					} 
				} 
			} 
			if (found && o!=d) { 
				int c=d; 
				while(c!=o) { 
					r.addFirst(c); 
					c=parents[c]; 
				} 
				
			} 

			else { 
				throw new AssertionError("wrong"); 
			} 
			return r; 
		} 
		else { 
			throw new AssertionError("wrong"); 
		}
	} 
} 
