package aula1b;
import java.util.Arrays;

public class Aula1 {

	// (a)
	public static int factorial(int n) {
		int r = 1;
		while (n >= 1) {
			r = r * n; // r *= n;
			n = n - 1; // n -= 1; // n--; // --n;
		}
		return r;
	}

	// (b)
	public static boolean memberQ(int n, int[] v) {
		boolean r = false;
		// for elemento in v:
		for (int elemento : v) {
			if (elemento == n) {
				r = true;
			}
		}
		/*
		// for i in range(len(v)):
		for (int i=0; i<v.length; i++) {
			if (v[i] == n) {
				r = true;
			}
		}
		*/
		/*
		int i = 0;
		while (i < v.length && !r) {
			if (v[i] == n) {
				r = true;
			}
			i++; // i = i+1
		}
		*/
		return r;
	}

	// (c)
	public static void selection_sort(int[] v) {
		int indmin, aux;
		for (int i = 0; i < v.length-1; i++) {
			indmin = i;
			// find minimum
			for (int j = i+1; j < v.length; j++) {
				if (v[j] < v[indmin]) {
					indmin = j;
				}
			}

            // swap minimum in right place
			aux = v[i];
			v[i] = v[indmin];
			v[indmin] = aux;
		}
	}

	// (e)
	public static int factorialRec(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n * factorialRec(n-1);
		}
	}

	// TPC: pesquisa binária, insertion sort, bubble sort

	public static void main(String[] args) {
		int k = 5;
		int [] v = {7,3,2,5,7,0,8,9,2,4,6,6};

		System.out.println("factorial(" + k + ") = " + factorial(k));

		System.out.println("memberQ(" + k + ",v) = " + memberQ(k,v));

		System.out.println(Arrays.toString(v));
		selection_sort(v);
		System.out.println(Arrays.toString(v));

		System.out.println("factorialRec(" + k + ") = " + factorialRec(k));
	}
}
