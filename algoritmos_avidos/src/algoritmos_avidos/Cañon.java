package algoritmos_avidos;

public class Cañon implements Comparable<Cañon>{
	private int id;
	private int pos;
	private int alcance;

	public Cañon(int id, int pos, int alcance) {
		super();
		this.id = id;
		this.pos = pos;
		this.alcance = alcance;
	}

	public int getAlcanceIzq() {
		return this.pos - this.alcance;
	}

	public int getAlcanceDer() {
		return this.pos + this.alcance;
	}

	public int getId() {
		return this.id;
	}

	public int compareTo(Cañon o) {
		if(this.getAlcanceIzq() < o.getAlcanceIzq())
			return -1;
		if(this.getAlcanceIzq() > o.getAlcanceIzq())
			return 1;
		return 0;
	}

	@Override
	public String toString() {
		return "Cañon " + this.id;
	}
	
	
}
