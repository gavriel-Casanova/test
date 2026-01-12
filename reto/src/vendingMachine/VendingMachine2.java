package vendingMachine;

import java.text.DecimalFormat;
import java.util.Scanner;

import controlador.controlDeEntrada;

public class VendingMachine2 {

	public static Scanner sc = new Scanner(System.in);
	public static DecimalFormat formato = new DecimalFormat("#.00");

	private static final String ADMIN_USER = "admin";
	private static final String ADMIN_PASS = "1234";

	public static void incializacion(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {

		// productos de tipo 1 = bebidas
		nombreProducto[0] = "CocaCola";
		precioProducto[0] = 2;
		tipoProducto[0] = 1;

		nombreProducto[1] = "Red Bull";
		precioProducto[1] = 2.50;
		tipoProducto[1] = 1;

		nombreProducto[2] = "Cafe Ecologico";
		precioProducto[2] = 1.60;
		tipoProducto[2] = 1;

		// productos de tipo 2 = chuches
		nombreProducto[3] = "Gominolas";
		precioProducto[3] = 3;
		tipoProducto[3] = 2;

		nombreProducto[4] = "Regaliz Negro";
		precioProducto[4] = 1.30;
		tipoProducto[4] = 2;

		nombreProducto[5] = "Chicles";
		precioProducto[5] = 1;
		tipoProducto[5] = 2;

		// productos de tipo 3 = snack
		nombreProducto[6] = "Doritos";
		precioProducto[6] = 2.50;
		tipoProducto[6] = 3;

		nombreProducto[7] = "Patatas Fritas";
		precioProducto[7] = 1.50;
		tipoProducto[7] = 3;

		nombreProducto[8] = "Gusanitos";
		precioProducto[8] = 1.20;
		tipoProducto[8] = 3;

		// productos de tipo 4 = bolleria
		nombreProducto[9] = "Croassant";
		precioProducto[9] = 2;
		tipoProducto[9] = 4;

		nombreProducto[10] = "Napolitana de chocolate";
		precioProducto[10] = 3.50;
		tipoProducto[10] = 4;

		nombreProducto[11] = "Bollo de mantequilla";
		precioProducto[11] = 3.50;
		tipoProducto[11] = 4;

	}

	public static void imprimirCarrito(String[] nombreProducto, double[] precioProducto, int[] carrito,
			int contadorCarrito) {
		System.out.println("En el carrito tienes: ");

		for (int i = 0; i < contadorCarrito; i++) {
			System.out.println((i + 1) + "	 --- 	" + nombreProducto[(carrito[i])] + " 	---		"
					+ formato.format(precioProducto[(carrito[i])]) + "€");
		}
	}

	public static void espera10s() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void vueltasCliente(double vueltas) {
		double[] monedas = { 500, 200, 100, 50, 20, 10, 5, 2, 1, 0.5, 0.20, 0.10, 0.05, 0.02, 0.01 };
		int[] devolver = { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };

		for (int i = 0; i < monedas.length; i++) {
			if (vueltas >= monedas[i]) {
				devolver[i] = (int) Math.floor(vueltas / monedas[i]);
				vueltas = vueltas - (devolver[i] * monedas[i]);
			}
		}

		for (int i = 0; i < monedas.length; i++) {
			if (devolver[i] > 0) {
				if (monedas[i] > 2) {
					System.out.println("Tienes " + devolver[i] + " billetes de: " + formato.format(monedas[i]) + "€");
				} else {
					System.out.println("Hay " + devolver[i] + " monedas de: " + formato.format(monedas[i]) + "€");
				}
			}
		}
	}

	public static void panelAdmin(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {

		boolean salir = false;
		do {
			System.out.println("====================================");
			System.out.println("          MENÚ ADMINISTRADOR         ");
			System.out.println("====================================");
			System.out.println("Tipos de producto:");
			System.out.println("  [1] Añadir producto");
			System.out.println("  [2] Modificar producto");
			System.out.println("  [3] Eliminar producto");
			System.out.println("  [4] Salir");
			System.out.println("====================================");
			System.out.print("→ ¿Cuál es su elección? ");
			int opcion = controlDeEntrada.pedirNumeroMenu1();

			switch (opcion) {
			case 1:
				anadirProducto(nombreProducto, precioProducto, tipoProducto);
				break;
			case 2:
				modificarProducto(nombreProducto, precioProducto, tipoProducto);
				break;
			case 3:
				eliminarProducto(nombreProducto, precioProducto, tipoProducto);
				break;
			case 4:
				salir = true;
				break;
			default:
			}
		} while (salir == false);
	}

	public static void anadirProducto(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {
		int indice = 0;

		// busca en el array una posicion vacia usando cmo referencia que todos los
		// productos van a tener un tipo entre 1 - 4, y va a ser 0 cuando este vacio
		while (tipoProducto[indice] != 0) {
			indice++;
		}

		System.out.println("Agreguemos los datos correspondientes");
		System.out.print("Nombre del producto: ");
		nombreProducto[indice] = sc.nextLine().trim();
		System.out.print("Precio del producto: ");
		precioProducto[indice] = controlDeEntrada.pedirNumeroDouble();
		System.out.print("Tipo del producto [1-4]: ");
		tipoProducto[indice] = controlDeEntrada.pedirNumeroMenu1();

		for (int i = 0; i < indice; i++) {
			try {
				// verifica que el producto no exista
				if ((nombreProducto[indice].equalsIgnoreCase(nombreProducto[i]))
						&& (tipoProducto[indice] == tipoProducto[i] && precioProducto[indice] == precioProducto[i])) {
					System.out.println("El producto que deseas ingresas existe en la lista de productos");
					nombreProducto[indice] = null;
					precioProducto[indice] = 0;
					tipoProducto[indice] = 0;
				}
			} catch (Exception e) {// atrapo la exepcion de la comparacion cuando es nula, ya que
														// recorro todo el array y en caso de no estar lleno algunos
														// valores seran null

			}
		}
	}

	public static void eliminarProducto(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {
		int opcion;
		boolean salir = false;
		do {
			// imprimir todos los productos
			for (int i = 0; i < tipoProducto.length; i++) {
				if (tipoProducto[i] == 1 || tipoProducto[i] == 2 || tipoProducto[i] == 3 || tipoProducto[i] == 4) {
					System.out.println((i + 1) + " -- " + nombreProducto[i] + " -- " + precioProducto[i]
							+ "€ -- El tipo de producto es " + tipoProducto[i]);
				}
			}

			System.out.print("Que producto desea eliminar: ");
			opcion = controlDeEntrada.pedirNumeroEntero() - 1;

			System.out.println("Estas seguro que deseas eliminar:");
			System.out.println((opcion + 1) + " -- " + nombreProducto[opcion] + " -- "
					+ formato.format(precioProducto[opcion]) + "€ -- Eltipo de producto es " + tipoProducto[opcion]);
			System.out.print("SI/NO: ");
			String confirmacion = sc.nextLine().trim().toUpperCase();

			if (confirmacion.equalsIgnoreCase("si")) {
				nombreProducto[opcion] = null;
				precioProducto[opcion] = 0;
				tipoProducto[opcion] = 0;

				System.out.println("Producto eliminado");
				salir = true;
			} else if (confirmacion.equalsIgnoreCase("no")) {
				System.out.println("Operacion cancelada");
				salir = true;
			} else {
				System.out.println("Producto no existe");
			}
		} while (salir == false);
	}

	public static void modificarProducto(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {
		int opcion;
		boolean salir = false;
		do {

			boolean exsiste = false;
			do {
				// imprimir todos los productos
				for (int i = 0; i < tipoProducto.length; i++) {
					if (tipoProducto[i] == 1 || tipoProducto[i] == 2 || tipoProducto[i] == 3 || tipoProducto[i] == 4) {
						System.out.println((i + 1) + " -- " + nombreProducto[i] + " -- " + precioProducto[i]
								+ "€ -- El tipo de producto es " + tipoProducto[i]);
					}
				}

				System.out.print("Cual es su eleccion a modificar: ");
				opcion = controlDeEntrada.pedirNumeroEntero() - 1;

				// agregar verificacion de que existe
				if (tipoProducto[opcion] == 0) {
					System.out.println("Producto no existe, vuelva a intentarlo");
				} else {
					exsiste = true;
				}
			} while (exsiste == false);

			System.out.println("====================================");
			System.out.println("        MODIFICAR PRODUCTO           ");
			System.out.println("====================================");
			System.out.println("¿Qué desea modificar?");
			System.out.println("  [1] Nombre");
			System.out.println("  [2] Precio");
			System.out.println("  [3] Tipo de producto");
			System.out.println("  [4] Salir");
			System.out.println("====================================");
			System.out.print("→ ¿Cuál es su elección? ");
			int modificacion = controlDeEntrada.pedirNumeroMenu1();

			switch (modificacion) {
			case 1:
				System.out.print("Cual es el nuevo nombre del producto? : ");
				nombreProducto[opcion] = sc.nextLine().trim();
				break;
			case 2:
				System.out.print("Cual es el nuevo precio del producto? : ");
				precioProducto[opcion] = controlDeEntrada.pedirNumeroDouble();
				break;
			case 3:
				System.out.print("Cual es el nuevo precio del producto? : ");
				tipoProducto[opcion] = controlDeEntrada.pedirNumeroMenu1();
				break;
			case 4:
				salir = true;
				break;
			default:

			}

		} while (salir != true);
	}


	private static void accionAdmin(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {
		System.out.print("Usuario: ");
		String usuario = sc.nextLine();
		System.out.print("Contraseña: ");
		String pass = sc.nextLine();

		if (usuario.equalsIgnoreCase(ADMIN_USER) && pass.equalsIgnoreCase(ADMIN_PASS)) {
			panelAdmin(nombreProducto, precioProducto, tipoProducto);
		} else {
			System.out.println("Usuario o contaseña incorrecta");
		}
	}

	private static void imprimirProductos(String[] nombreProducto, double[] precioProducto, int[] tipoProducto,
			int opcion) {
		for (int i = 0; i < tipoProducto.length; i++) {
			if (tipoProducto[i] == opcion) {
				System.out.println(
						(i + 1) + " -- " + nombreProducto[i] + " -- " + formato.format(precioProducto[i]) + "€");
			}
		}
	}

	private static boolean seguirComprando(String[] nombreProducto, double[] precioProducto, int[] carrito,
			int contadorCarrito) {
		boolean ret = false;
		System.out.println("Desea seguir comprando? si/no ");
		String otraCompra = sc.nextLine().trim();

		if (otraCompra.equalsIgnoreCase("No")) {
			ret = true;
		} else if (otraCompra.equalsIgnoreCase("si")) {
			imprimirCarrito(nombreProducto, precioProducto, carrito, contadorCarrito);
		} else {
			System.out.println("---------------------");
			System.out.println("| Vuelva a intentarlo |");
			System.out.println("---------------------");
		}
		return ret;
	}

	private static int cargarCarrito(String[] nombreProducto, double[] precioProducto, int[] tipoProducto, int[] carrito) {
		int contadorCarrito = 0;
		boolean comprarMas = false;
		do {

			Menus.menuCompras();
			int opcion = controlDeEntrada.pedirNumeroMenu1();
			imprimirProductos(nombreProducto, precioProducto, tipoProducto, opcion);

			System.out.print("Cual es su eleccion: ");
			opcion = controlDeEntrada.pedirNumeroEntero() - 1;
			carrito[contadorCarrito] = opcion;
			contadorCarrito++;

			comprarMas = seguirComprando(nombreProducto, precioProducto, carrito, contadorCarrito);

		} while (comprarMas == false);
		return contadorCarrito;
	}
	
	private static double listarCarrito(String[] nombreProducto, double[] precioProducto, int[] tipoProducto, int[] carrito, int ultimaPosLibre) {
		double ret = 0;
		System.out.println("Su compra total es de: ");
		System.out.println("");
		imprimirCarrito(nombreProducto, precioProducto, carrito, ultimaPosLibre);
		System.out.println("");
		
		for (int i = 0; i < ultimaPosLibre; i++) { 
			ret = ret + precioProducto[(carrito[i])];
		}
		return ret;
	}

	private static void accionUser(String[] nombreProducto, double[] precioProducto, int[] tipoProducto) {
		int[] carrito = new int[20];

		int ultimaPosLibre = cargarCarrito(nombreProducto, precioProducto, tipoProducto, carrito);

		double precioTotal = listarCarrito (nombreProducto, precioProducto, tipoProducto, carrito, ultimaPosLibre);
		
		precioTotal = precioTotal + (precioTotal * 0.21); // aplica el IVA
		System.out.println("El precio total de su compra es: " + formato.format(precioTotal) + "€");
		System.out.println("");
		double dineroIngresado = 0;

		while (dineroIngresado < precioTotal) {
			System.out.println("Cuanto dinero desea ingresar: ");
			dineroIngresado = controlDeEntrada.pedirNumeroDouble();
			if (dineroIngresado < precioTotal) {
				System.out.println("Dinero insuficiente");
			}
		}

		if (dineroIngresado == precioTotal) {
			System.out.println("Gracias por su compra");
			espera10s();
		} else {
			double vueltas = dineroIngresado - precioTotal;
			vueltasCliente(vueltas);
			espera10s();
		}
	}


	private static void ejecutar() {
		String admin = "";

		String[] nombreProducto = new String[40];
		double[] precioProducto = new double[40];
		int[] tipoProducto = new int[40];

		incializacion(nombreProducto, precioProducto, tipoProducto);

		while (true) {
			Menus.menuBienvenida();
			admin = sc.nextLine().toUpperCase().trim();

			if (admin.equalsIgnoreCase(ADMIN_USER)) {
				accionAdmin(nombreProducto, precioProducto, tipoProducto);
			} else {
				accionUser(nombreProducto, precioProducto, tipoProducto);
			}
		}
	}

	public static void main(String[] args) {
		try {
			ejecutar();
		} catch (Exception e) {
			System.out.println("Error inesperado del programa");
		}
	}
}
