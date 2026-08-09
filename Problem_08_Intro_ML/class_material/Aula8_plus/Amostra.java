
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public class Amostra implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	private ArrayList<int []> list;
	
	
	public boolean MemberQ(int v[]) {
		if(list.size() == 0 || list.get(0).length != v.length)
			return false;
		for (int u[] : list) {
			boolean found = true;
			for (int i = 0; found && i < v.length; i++) 
				if (v[i] != u[i])
					found = false;
			if(found)
				return true;
		}
		return false;
	}

	public Amostra() {
		this.list = new ArrayList<int []>();
	}

	public Amostra(String csvFile) {
		this.list = new ArrayList<int []>();;

		BufferedReader br = null;
		String line = "";
		String cvsSplitBy = ",";

		try {
			br = new BufferedReader(new FileReader(csvFile));
			while ((line = br.readLine()) != null) {

				// use comma as separator
				String[] country     = line.split(cvsSplitBy);
				int[] stringToIntVec = new int[country.length];
				for (int i = 0; i < country.length; i++)
					stringToIntVec[i] = Integer.parseInt(country[i]);	
				add(stringToIntVec);
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public void add (int[] v){
		list.add(v);
	}
	
	
	@Override
	public String toString() {
		String s="";
		if (list.size()>0) s+=Arrays.toString(list.get(0));
		for (int i=0; i<list.size();i++)
			s+="\n"+Arrays.toString(list.get(i));
			
		return s;
	}
	

	public static void main(String[] args) {
		Amostra amostra = new Amostra("bcancer.csv");
		System.out.println(amostra);
	}

}

