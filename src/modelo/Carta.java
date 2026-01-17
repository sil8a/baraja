package modelo;

public class Carta {

	private String palo;
	private int numeroDeCarta;

	public Carta() {
	}

	public Carta(String palo, int numeroDeCarta) {

		this.palo = palo;
		this.numeroDeCarta = numeroDeCarta;
	}

	public String getPalo() {
		return palo;
	}

	public void setPalo(String palo) {
		this.palo = palo;
	}

	public int getNumeroDeCarta() {
		return numeroDeCarta;
	}

	public void setNumeroDeCarta(int numeroDeCarta) {
		this.numeroDeCarta = numeroDeCarta;
	}

	@Override
	public String toString() {
		return this.palo + " " + this.numeroDeCarta;
	}

}
