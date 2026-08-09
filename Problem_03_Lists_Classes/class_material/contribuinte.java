import java.util.Objects;

class contribuinte {
	private String nome;
	private int nif;
	private int cc;
	
	
	
	@Override
	public String toString() {
		return "contribuinte [nome=" + nome + ", nif=" + nif + ", cc=" + cc + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(cc, nif, nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		contribuinte other = (contribuinte) obj;
		return cc == other.cc && nif == other.nif && Objects.equals(nome, other.nome);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getNif() {
		return nif;
	}

	public void setNif(int nif) {
		this.nif = nif;
	}

	public int getCc() {
		return cc;
	}

	public void setCc(int cc) {
		this.cc = cc;
	}

	public contribuinte(String nome, int nif, int cc) {
		super();
		this.nome = nome;
		this.nif = nif;
		this.cc = cc;
	}

	public int compareTo(contribuinte c) {
		return this.nif == c.nif ? 0 : this.nif < c.nif ? -1 : 1;
	}
	
	public static void main(String[] args) {
		contribuinte c1 = new contribuinte("Ana Bela", 123456, 987654);
		contribuinte c2 = new contribuinte("Ze Manel", 154239, 786542);
		System.out.println(c1);
		System.out.println(c1.compareTo(c2));
		System.out.println(c2.compareTo(c1));
	}
	
}
