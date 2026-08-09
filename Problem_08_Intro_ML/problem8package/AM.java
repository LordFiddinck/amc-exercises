package problem8package; 

import java.io.BufferedReader; 
import java.io.FileInputStream; 
import java.io.FileOutputStream; 
import java.io.FileReader; 
import java.io.ObjectInputStream; 
import java.io.ObjectOutputStream; 
import java.io.Serializable; 
import java.util.ArrayList; 
import java.util.Arrays; 

public class AM implements Serializable { 
	private static final long serialVersionUID = 1L; 

	ArrayList<int[]> lista = new ArrayList<int[]>();

	public void add(int[] a){
		lista.add(a);
	}

	@Override
	public String toString() {
		String r = "";
		for (int[] is : lista) {
			r += "" + Arrays.toString(is) + "\n";
		}
		return r;
	}
	
	public void readCSV(String path) { // i
		try {
			BufferedReader br = new BufferedReader(new FileReader(path));
			String line;
			while ((line = br.readLine()) != null) {
				// map(int, line.split(","))
				int[] values = Arrays.stream(line.split(",")).mapToInt(Integer::parseInt).toArray();
				this.add(values);
			}
			br.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void writeAm(String path) { // ii
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path));
			oos.writeObject(this);
			oos.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void readAm(String path) { // iii
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path));
			AM amostra = (AM) ois.readObject();
			this.lista = amostra.lista;
			ois.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void main(String[] args) { 
		//String path = "/home/user/downloads/datasets_proj/hepatitis.csv"; 
		String path = "C:\\Users\\frede\\OneDrive\\Ambiente de Trabalho\\Técnico\\3\\Algoritmos e Modelação Computacional\\Projeto - Amostra\\amostra\\bcancer.csv"; 
		AM amostra = new AM(); 
		amostra.readCSV(path);
		System.out.println(amostra); 
		System.out.println();
		String pathSer = "C:\\\\Users\\\\frede\\\\OneDrive\\\\Ambiente de Trabalho\\\\Técnico\\\\3\\\\Algoritmos e Modelação Computacional\\\\Projeto - Amostra\\\\amostra\\\\testeSer.txt"; 
		amostra.writeAm(pathSer); 
		amostra.readAm(pathSer); 
		System.out.println(amostra); 
	} 
} 
