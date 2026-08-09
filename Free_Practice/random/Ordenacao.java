package random; 

public class Ordenação { 
	
	int[] vetor; 
	int size; 
	
	public Ordenação(int[] vector) { 
		vetor=vector; 
		size=vetor.length; 
	} 
	
	public void insertionsort() { 
		int i,j,aux; 
		i=1; 
		while (i<size) { 
			j=i-1; 
			aux=vetor[i]; 
			while (j>=0 && vetor[j]>aux) { 
				vetor[j+1]=vetor[j]; 
				j--; 
			} 
			vetor[j+1]=aux; 
			i++; 
		} 
	} 
	
	public void bubblesort() { 
		int i,j,aux; 
		i=size; 
		while (i>=0) { 
			j=1; 
			while (j<i) { 
				if (vetor[j-1]>vetor[j]) { 
					aux=vetor[j-1]; 
					vetor[j-1]=vetor[j]; 
					vetor[j]=aux; 
				} 
				j++; 
			} 
			i--; 
		} 
	} 
	
	public int partition(int left, int right) { 
		int i=left; 
		int point=vetor[i]; 
		int j=i+1; 
		int aux; 
		while (j<right) { 
			if (vetor[j]<point) { 
				i++; 
				aux=vetor[j]; 
				vetor[j]=vetor[i]; 
				vetor[i]=aux; 
			} 
			j++; 
		} 
		aux=vetor[i]; 
		vetor[i]=vetor[left]; 
		vetor[left]=aux; 
		return i; 
	}
	
	public void quicksort(int left, int right) { 
		if (left<right) { 
			int r=partition(left, right); 
			quicksort(left,r); 
			quicksort(r+1,right); 
		} 
	} 
	
	public String toString() { 
		String s="["; 
		int i=0; 
		while (i<size-1) { 
			s+=vetor[i]+","; 
			i++; 
		} 
		s+=vetor[i]+"]"; 
		return s; 
	}
} 
