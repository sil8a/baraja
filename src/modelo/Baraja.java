package modelo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public class Baraja {

	private ArrayList<Carta> baraja;

	private ArrayList<Carta> monton;

	public Baraja() {
		baraja = inicializarBaraja();
		monton = new ArrayList<Carta>();
	}

	private ArrayList<Carta> inicializarBaraja() {
		ArrayList<Carta> b = new ArrayList<Carta>();
		String[] palos = { "Oros", "Copas", "Bastos", "Espadas" };
		for (int i = 0; i < palos.length; i++) {
			for (int j = 1; j < 13; j++) {
				if (j != 8 && j != 9) {
					b.add(new Carta(palos[i], j));
				}
			}
		}
		return b;
	}

	public void barajar() {
		Collections.shuffle(baraja);
	}

	public Carta siguienteCarta() {
		Carta c = null;
		if (baraja.size() > 0) {
			c = baraja.get(0);
			baraja.remove(0);
			monton.add(c);
		}
		return c;
	}

	public int cartasDisponibles() {
		return baraja.size();
	}

	public ArrayList<Carta> darCartas(int numeroCartasSolicitadas) {
		ArrayList<Carta> cartasSolicitadas = new ArrayList<Carta>();
		if (baraja.size() >= numeroCartasSolicitadas) {
			for (int i = 0; i < numeroCartasSolicitadas; i++) {

				cartasSolicitadas.add(baraja.get(0));
				monton.add(baraja.get(0));
				baraja.remove(0);
			}
		} else
			cartasSolicitadas = null;

		return cartasSolicitadas;
	}

	public ArrayList<Carta> cartasMonton() {
		return monton;
	}

	public ArrayList<Carta> mostrarBaraja() {

		return baraja;
	}

}
