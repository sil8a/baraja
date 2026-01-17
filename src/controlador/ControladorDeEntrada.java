package controlador;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ControladorDeEntrada {

	private static Scanner sc = new Scanner(System.in);

	public static int esMenu() {
		System.out.println("0. Salir");
		System.out.println("1. Barajar");
		System.out.println("2. Siguiente carta");
		System.out.println("3. Cartas disponibles");
		System.out.println("4. Pedir cartas");
		System.out.println("5. Mostrar monton");
		System.out.println("6. Mostrar Baraja");
		System.out.println("indique la opcion a ejecutar");
		int opcion = -1;
		do {
			try {
				opcion = sc.nextInt();
				if (opcion < 0 || opcion > 6) {
					System.out.println("ERROR, introduce un valor entre 0 y 6");
				}
			} catch (InputMismatchException e) {
				sc.next();
				System.out.println("ERROR, introduce un valor numerico");

			}
		} while (opcion < 0 || opcion > 6);

		return opcion;
	}

	public static int definirNumeroCartasSolicitadas() {

		int opcion = -1;
		do {
			System.out.println("Indique cuantas cartas quiere");
			try {
				opcion = sc.nextInt();
				if (opcion < 0 || opcion > 39) {
					System.out.println("Indique un numero positivo menor que 40");
				}
			} catch (InputMismatchException e) {
				System.out.println("ERROR, introduce un valor numerico");

			}
		} while (opcion < 1);

		return opcion;
	}

}
