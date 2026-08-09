package random; 

public class LCS { 
	public static void main(String[] args) { 
		int [] Y= {10,20,30,40,50,60,70,10,2}; 
		int [] X={1,2,3,4,5,6,7,8,9}; 
		int m = X.length, n = Y.length; 
		int[][] opt = new int[m+1][n+1]; 
		for (int i = 1; i <= m; i++) { 
			for (int j = 1; j <= n; j++) { 
				if (X[i-1] == Y[j-1]) opt[i][j] = opt[i-1][j-1] + 1; 
				else opt[i][j] = Math.max(opt[i-1][j], opt[i][j-1]); 
			} 
		} 
		int i = m-1, j = n-1; 
		int l=opt[m][n]; 
		int [] Z=new int[l]; 
		while(i >= 0 && j >= 0 && l>0) { 
			if (X[i] == Y[j]) { 
				l--; 
				Z[l]=X[i]; 
				i--; 
				j--; 
			} 
			else if (opt[i][j+1] > opt[i+1][j]) i--; 
			else j--; 
		} 
		for (int a:Z) System.out.println(a); 
	} 
} 
