package vendingMachine;

public class Menus {

	public static void menuBienvenida() {
		System.out.println("╔════════════════════════════════════════════╗");
		System.out.println("║                                            ║");
		System.out.println("║         ¡Bienvenido a Elorrieta Vending!   ║");
		System.out.println("║                                            ║");
		System.out.println("╚════════════════════════════════════════════╝");
		System.out.println();
		System.out.println("             Pulsa Enter para continuar...");
		System.out.println();
	}

	public static void menuCompras() {
		System.out.println("====================================");
		System.out.println("           TIPOS DE PRODUCTO         ");
		System.out.println("====================================");
		System.out.println("  [1] Bebidas");
		System.out.println("  [2] Chuches");
		System.out.println("  [3] Snacks");
		System.out.println("  [4] Bollería");
		System.out.println("====================================");
		System.out.print("→ ¿Cuál es su elección? ");
	}
}
