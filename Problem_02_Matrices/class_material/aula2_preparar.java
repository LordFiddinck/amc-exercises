import java.util.Arrays;

public class aula2_preparar {

	
	public static double trace(double M[][]) {
		float r = 0;
		for (int i = 0; i < M.length; i++)
			r += M[i][i];
		return r;
	}
	
	public static boolean memberQ(double x, double M[][]) {
		for (double[] fs : M) 
			for (double y : fs) 
				if(Math.abs(x-y)<10E-16)
					return true;
		return false;
	}
	
	public static double[][] product(double A[][], double B[][]){
		/** Verificar que são matrizes e com dim apropriadas **/
		int cols = A[0].length;
		for (double[] ds : A)
			if(cols != ds.length)
				throw new RuntimeException("Inputs must be matrices!");
		cols = B[0].length;
		for (double[] ds : B)
			if(cols != ds.length)
				throw new RuntimeException("Inputs must be matrices!");
		if(A[0].length != B.length)
			throw new RuntimeException("Incompatible dimensions!");
		
		/** Produto matricial **/
		double R[][] = new double[A.length][B[0].length];
		for (int i = 0; i < R.length; i++) 
			for (int j = 0; j < R[0].length; j++) 
				for (int k = 0; k < B.length; k++) 
					R[i][j] += A[i][k]*B[k][j];
		return R;
	}
	
	public static double[][] minorMatrix(double M[][],int l,int c) {
		double R[][] = new double[M.length-1][M[0].length-1];
		for (int i = 0; i < R.length; i++) 
			for (int j = 0; j < R[0].length; j++) 
				R[i][j] = M[i < l ? i : i+1][j < c ? j : j+1];
		return R;
	}
	
	public static double determinant(double M[][]) {
		/** Ver se M e quadrada **/
		if(M.length != M[0].length)
			throw new RuntimeException("Incompatible dimensions!");
		/****/
		if(M.length==1)
			return M[0][0];
		double det = 0;
		for (int i = 0; i < M.length; i++) 
			det += Math.pow(-1,i) * M[i][0] * determinant(minorMatrix(M,i,0));
		return det;
	}
	
	public static double[][] inverse(double M[][]) {
		/** Ver se M e quadrada **/
		if(M.length != M[0].length)
			throw new RuntimeException("Incompatible dimensions!");
		/****/
		double R[][]   = new double[M.length][M.length];
		double det_inv = 1/determinant(M);
		for (int i = 0; i < R.length; i++) 
			for (int j = 0; j < R[0].length; j++) 
				R[j][i] = det_inv * Math.pow(-1, i+j)*
						determinant(minorMatrix(M,i,j));
		return R;
	}
	
	public static double[] solve(double A[][], double b[]) {
		double r[]   = new double[A.length];
		double B[][] = new double[b.length][1];
		for (int i = 0; i < B.length; i++) {B[i][0] = b[i];}
		double R[][] = product(inverse(A),B);
		for (int i = 0; i < R.length; i++) {r[i] = R[i][0];}
		return r;
	}
	

	public static double[][] matrixPow(double M[][],int k) {
		/** Ver se M e quadrada **/
		if(M.length != M[0].length)
			throw new RuntimeException("Incompatible dimensions!");
		/****/
		double R[][]   = new double[M.length][M.length];
		for (int i = 0; i < R.length; i++) 
			R[i][i] = 1;
		return matrixPow(M,R,k,0);	
	}
	
	
	private static double[][] matrixPow(double[][] M, double[][] R, int k, int j) {
		if(k == 0 || k == j)
			return R;
		else if(k == 1)
			return M;
		else if (j > 1 && j*j <= k)
			return matrixPow(M,product(R,R),k,j*j);
		else
			return matrixPow(M,product(R,M),k,j+1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double [][] M = {{.2,1.4,-2.7},{3.9,-9.1,1},{0,-.2,.34}};
		System.out.println(trace(M));
		System.out.println(memberQ(-0.2, M));
		System.out.println(memberQ(-0.21,M));
		double [][] A = {{.2,1.4,-2.7},{3.9,-9.1,1}};
		double [][] B = {{.1,.4},{-.5,1.3},{1,-1}};
		System.out.println(Arrays.deepToString(product(A,B)));
		System.out.println(Arrays.deepToString(minorMatrix(A,1,1)));
		System.out.println(determinant(M));
		System.out.println(Arrays.deepToString(inverse(M)));
		System.out.println(Arrays.deepToString(product(inverse(M),M)));
		System.out.println(Arrays.toString(solve(M,new double[]{1.0,0,0})));
		System.out.println(Arrays.deepToString(matrixPow(M,5)));

	}

}
