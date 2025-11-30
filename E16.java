import java.util.*;
class E16 {
	public static void main(String a []) {
	Scanner sc = new Scanner(System.in);
	String[][] articulos = new String[3][4];
	System.out.println("registro de artículos: Camisa, Zapato, Pantalón\n");
	for (int i = 0; i < 3; i++) {
		if (i == 0) articulos[i][0] = "camisa";
		if (i == 1) articulos[i][0] = "zapato";
		if (i == 2) articulos[i][0] = "pantalón";
		System.out.println("artículo: " + articulos[i][0]);
		System.out.print("talla: ");
		articulos[i][1] = sc.nextLine();
		System.out.print("color: ");
		articulos[i][2] = sc.nextLine();
		System.out.print("Precio: ");
		articulos[i][3] = sc.nextLine();
		System.out.println();
	}
	System.out.println("\nINFORMACIÓN DE ARTÍCULOS:");
	System.out.println("Nombre\nTalla\nColor\nPrecio");
	for (int i = 0; i < 3; i++) {
		System.out.println(articulos[i][0] + "\n" +
			articulos[i][1] + "\n" +
			articulos[i][2] + "\n" +
			articulos[i][3]);
		}
	}
}