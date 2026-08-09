package problem3package;

public class Contribuinte { 
	public String nome; 
	private int cc; 
	private int nif; 
	public Contribuinte(String n,int c, int i) { 
		nome=n; 
		setCc(c); 
		setNif(i); 
	} 
	public int getCc() { 
		return cc; 
	} 
	
	private void setCc(int cc) { 
		this.cc=cc; 
	} 
	
	public int getNif() { 
		// FIX: was "return cc;" (copy-pasted from getCc() above)
		return nif; 
	} 
	
	private void setNif(int nif) { 
		this.nif=nif; 
	} 
	
	public String toString() { 
		return nome+" cujo cc é "+cc+", com o NIF "+nif; 
	} 
	
	public int compareTo(Contribuinte c) { 
		if(nif<c.nif) return -1; 
		if(nif==c.nif) return 0; 
		return 1; 
	} 
}
