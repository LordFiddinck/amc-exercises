package problem2package;

public class Second {
	public static int trace(double[][]A) { 
		if(A==null) { 
			System.out.println("Fatal error"); 
			System.exit(0); 
		} 
		int i,j,t,l; 
		i=A.length; 
		j=A[0].length; 
		if(i!=j) { 
			System.out.println("Fatal error"); 
			System.exit(0); 
		} 
		t=0; 
		l=0; 
		while(l<i) { 
			t+=A[l][l]; 
			l++; 
		} 
		return t; 
	} 
	
	public static boolean presence(double[][]A,int element) { 
		if(A==null) { 
			return false; 
		} 
		int i,j,l; 
		i=A.length; 
		j=A[0].length; 
		boolean t; 
		t=false; 
		l=0; 
		while(!t && l<i) { 
			int z; 
			z=0; 
			while(!t && z<j) { 
				if(A[l][z]==element) { 
					t=true; 
				} 
				z++; 
			} 
			l++; 
		} 
		return t;
	} 
	
	public static int productl(double[][]A, int l,double[][]B, int z) { 
		int r=0,a=0,b=0; 
		while(a<A.length && b<B[0].length) { 
			r+=A[l][a]*B[b][z]; 
			a++; 
			b++; 
		}
		return r; 
	} 
	
	public static double[][] product(double[][]A,double[][]B) { 
		int a,b; 
		a=A[0].length; 
		b=B.length;
		if(a!=b) { 
			System.out.println("nope"); 
			System.exit(0); 
		} 
		int i,j,l,z; 
		i=A.length; 
		j=B[0].length; 
		double[][] R=new double[i][j]; 
		l=0; 
		while(l<i) { 
			z=0; 
			while(z<j) { 
				R[l][z]=productl(A,l,B,z); 
				z++; 
			} 
			l++; 
		} 
		return R; 
		
	} 
	
	public static double[][] minormatrix(double[][] A,int a,int c) { 
		int i,j; 
		i=A.length-1; 
		j=A[0].length-1; 
		double[][] R=new double[i][j]; 
		int l=0,z,sl=0,sc; 
		while(l<=i) { 
			if(l!=a-1) { 
				z=0; 
				sc=0; 
				while(z<=a) { 
					if(z!=c-1) {
						R[l-sl][z-sc]=A[l][z]; 
					} 
					else {
						sc=1; 
					}
					z++; 
				} 
			} 
			else { 
				sl=1; 
			}
			l++; 			
		} 
	return R; 	
	} 
	
	public static int determinant(double[][] A) {
		int a=A.length; 
		int r=0; 
		if(a==1) { 
			r+=A[0][0]; 
		} 
		else { 
			int i=0; 
			while(i<a) { 
				// FIX: "^" is bitwise XOR in Java, not exponentiation, so (-1)^(a+1) did not alternate the sign as intended
				r+=((i%2==0)?1:-1)*A[0][i]*determinant(minormatrix(A,1,i)); 
				i++; 
			} 
		} 
		return r; 
	}
	
	public static void main(String[] args) { 
		double[][]A=new double[2][2]; 
		A[0][1]=1; 
		A[0][0]=1; 
		A[1][1]=1; 
		A[1][0]=1; 
		double[][]C=new double[2][2]; 
		C[0][1]=0; 
		C[0][0]=1; 
		C[1][1]=1; 
		C[1][0]=0; 
		double[][]B=null; 
		System.out.println(trace(A)); 
		System.out.println(presence(A,1)); 
		System.out.println(productl(A,0,C,1)); 
		System.out.println(minormatrix(A,1,1)); 
		System.out.println(determinant(C)); 
		System.out.println(trace(B)); 
	} 

} 
