package vista;

import java.util.ArrayList;

import controlador.ControladorDeEntrada;
import modelo.Baraja;
import modelo.Carta;

public class VistaPrincipal {

	public static void ejecutar() {
		Baraja b = new Baraja();
		menu(b);
	}

	public static void menu(Baraja b) {

		int opcion = ControladorDeEntrada.esMenu();
		ejecutarAccionMenu(opcion, b);
	}

	private static void ejecutarAccionMenu(int opcion, Baraja b) {
		switch (opcion) {
		case 1:
			b.barajar();
			System.out.println("Barajando...");
			menu(b);
			break;
		case 2:
			Carta siguienteCarta = b.siguienteCarta();
			if (siguienteCarta == null) {
				System.out.println("No quedan cartas");
			} else {
				System.out.println(siguienteCarta);
			}
			menu(b);
			break;
		case 3:
			System.out.println("Quedan: " + b.cartasDisponibles() + " cartas disponibles");
			menu(b);
			break;
		case 4:
			ArrayList<Carta> cartasSolicitadas = b.darCartas(ControladorDeEntrada.definirNumeroCartasSolicitadas());
			if (cartasSolicitadas == null) {
				System.out.println("ERROR, no hay suficientes cartas");
			} else {
				for (int i = 0; i < cartasSolicitadas.size(); i++) {

					System.out.println(cartasSolicitadas.get(i));
				}
			}
			menu(b);
			break;
		case 5:
			ArrayList<Carta> cartasMonton = b.cartasMonton();
			for (int i = 0; i < cartasMonton.size(); i++) {
				System.out.println(cartasMonton.get(i));
			}
			menu(b);
			break;
		case 6:
			ArrayList<Carta> cartasBaraja = b.mostrarBaraja();
			for (int i = 0; i < cartasBaraja.size(); i++) {
				System.out.println(cartasBaraja.get(i));
			}
			menu(b);
			break;
		case 0:
			System.out.println("Saliendo...");
			break;

		}

	}

	public static void main(String[] args) {
		ejecutar();

	}

}
