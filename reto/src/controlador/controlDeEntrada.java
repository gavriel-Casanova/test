package controlador;

import java.util.InputMismatchException;
import java.util.Scanner;

public class controlDeEntrada {

	public static Scanner sc = new Scanner(System.in);

	public static int pedirNumeroEntero() {
		boolean numeroValido = false;
		int numero = 0;
		do {
			try {
				numero = sc.nextInt();
				numeroValido = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Lo siento, se esperaba un numero");
				System.out.println("Ingrese nuevamente la opcion: ");
			}
		} while (!numeroValido);

		return numero;
	}

	public static int pedirNumeroEnteroRango(int minimo, int maximo) {
		boolean numeroValido = false;
		int numero = 0;
		do {
			try {
				numero = sc.nextInt();
				numeroValido = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Lo siento, se esperaba un numero");
			}
		} while (!numeroValido || numero < minimo || numero > maximo);
		return numero;
	}

	public static int validarArray(int tamaño) {
		int opcion = 0;
		boolean numeroValido = false;
		do {
			try {
				System.out.println("Indica la opcion que quieres elegir: ");
				opcion = sc.nextInt();
				numeroValido = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Introduce un valor numerico entre 0 y " + tamaño);
			}
		} while (!numeroValido || opcion > tamaño || opcion < 0);

		return opcion;
	}

	public static int pedirOpcionMenu() {
		boolean numeroValido = false;
		int numero = 0;
		do {
			try {
				numero = sc.nextInt();
				numeroValido = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.print("Lo siento, se esperaba un numero, ");
				System.out.println("Ingrese nuevamente la opcion: ");
			}
		} while (!numeroValido);

		return numero;
	}

	public static int pedirNumeroMenu1() {
		boolean numeroValido = false;
		int numero = 5;
		do {
			try {
				numero = sc.nextInt();

				if (numero < -1 || numero > 4) {
					System.out.println("Lo siento, se esperaba un numero dentro de los indidcados");
					System.out.print("Ingrese nuevamente la opcion: ");
				} else {
					numeroValido = true;
				}
			} catch (InputMismatchException e) {

				System.out.println("Lo siento, se esperaba un numero del menu");
				System.out.print("Ingrese nuevamente la opcion: ");
			}

			sc.nextLine();
		} while (!numeroValido || (numero < -1 || numero > 4));
		return numero;
	}

	public static int pedirNumeroTipos() {
		boolean numeroValido = false;
		int numero = 5;
		do {
			try {
				numero = sc.nextInt();

				if (numero < 0 || numero > 4) {
					System.out.println("Lo siento, se esperaba un numero dentro de los indidcados");
					System.out.print("Ingrese nuevamente la opcion: ");
				} else {
					numeroValido = true;
				}
			} catch (InputMismatchException e) {

				System.out.println("Lo siento, se esperaba un numero del menu");
				System.out.print("Ingrese nuevamente la opcion: ");
			}

			sc.nextLine();
		} while (!numeroValido || (numero < 0 || numero > 4));
		return numero;
	}

	public static String pedircharrespuestas() {
		sc.nextLine();
		boolean charValido = false;
		String letraSt = "";
		// char letra = 0;
		do {
			try {
				// letra = sc.nextLine().trim().charAt(0);
				letraSt = Character.toString(sc.nextLine().toUpperCase().trim().charAt(0));

				if (letraSt != "admin" || letraSt != "S" || letraSt != "N") {
					System.out.print("Lo siento, se esperaba un numero del menu, ");
					System.out.print("Ingrese nuevamente la opcion: ");
				} else {
					charValido = true;
				}
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Lo siento, se esperaba una opcion del menu");
				System.out.print("Ingrese nuevamente la opcion: ");
			}

		} while (!charValido || letraSt.equalsIgnoreCase("admin") || letraSt.equalsIgnoreCase("s")
				|| letraSt.equalsIgnoreCase("N"));
		return letraSt;
	}

	public static double pedirNumeroDouble() {
		boolean numeroValido = false;
		double numero = 0;
		do {
			try {
				numero = sc.nextDouble();
				numeroValido = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.print("Lo siento, se esperaba un numero, ");
				System.out.print("Ingrese nuevamente la opcion: ");
			}
		} while (!numeroValido);

		return numero;
	}

	public static String respuestaBinaria() {
		sc.nextLine();
		String r = null;
		boolean correcto = false;
		while (correcto == false) {
			r = sc.next().trim();

			if (r.equalsIgnoreCase("si") || r.equalsIgnoreCase("s")) {
				correcto = true;
				r= "si";
			} else if (r.equalsIgnoreCase("no") ||r.equalsIgnoreCase("n")) {
				correcto = true;
				r= "no";
			} else {
				System.out.print("No es la respuesta esperada, vuelva a intentarlo: ");
			}

		}

		return r;
	}
}