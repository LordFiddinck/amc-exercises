package random; 

public class Testes { 
	
	public static void main(String[] args) { 
		int[] vetor=new int[5]; 
		vetor[0]=3; 
		vetor[1]=2; 
		vetor[2]=3; 
		vetor[3]=4; 
		vetor[4]=1; 
		Ordenação order=new Ordenação(vetor); 
		System.out.println(order); 
		order.quicksort(0, 5); 
		System.out.println(order); 
		
	} 
	
} 
