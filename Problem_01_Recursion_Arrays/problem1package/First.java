package problem1package;

public class First { 
	
	public static int factorial(int n) { 
		int i,r; 
		r=1; 
		i=2; 
		while(i<=n){ 
			r=r*i; 
			i++; 
		}
		return r; 
	} 
	
	public static int factoriallento(int n) { 
		if (n<2) { 
			return 1; 
		} 
		else { 
			return n*factoriallento(n-1); 
		}
	}
	
	public static boolean presence(int n, int[] a) { 
		int i,s; 
		s=a.length; 
		i=0; 
		boolean r; 
		r=false; 
		while(i<s && !r) { 
			if (a[i]==n){ 
				r=true; 
			}
			else { 
				i++; 
			} 
		}
		return r; 
	} 
	
	public static boolean presencerecursive(int n, int[] a) { 
		int i,s; 
		s=a.length; 
		i=0; 
		boolean r; 
		r=false; 
		while(i<s && !r) { 
			if (a[i]==n){ 
				r=true; 
			}
			else { 
				i++; 
			} 
		}
		return r; 
	} 
	
	public static int[] selection(int[] a,int[] v) { 
		int i,p; 
		p=0; 
		i=a.length; 
		while (p<i-1) { 
			int w,curr; 
			w=p+1; 
			curr=a[p]; 
			while (w<i) { 
				if (a[w]<curr) { 
				curr=a[w]; 
				} 
				w++; 
			} 
			v[p]=curr; 
			p++; 
		} 
		return v; 
	} 
	
	public static int[] selection2(int[] a,int[] v) { 
		int i,p; 
		p=0; 
		i=a.length; 
		while (p<i-1) { 
			int w,curr; 
			w=p+1; 
			curr=a[p]; 
			while (w<i) { 
				if (a[w]<curr) { 
				curr=a[w]; 
				} 
				w++; 
			}
			p++; 
			v[p]=curr; 
		} 
		return v; 	
	} 
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		System.out.println("Teste"); 
		System.out.println(factorial(5)); 
		System.out.println(factoriallento(5)); 
		int a[]=new int[5]; 
		a[0]=1; 
		a[1]=2; 
		a[2]=3; 
		a[3]=4; 
		a[4]=5; 
		int v[]=new int[5]; 
		System.out.println(presence(5,a)); 
		System.out.println(presence(6,a)); 
		System.out.println(selection(a,v)); 
	}

}
