import java.util.*;
class E17 {
	public static void main(String a []) {
	Scanner sc = new Scanner(System.in);
	System.out.print("¿Cuántos atletas deseas registrar? ");
	int n = sc.nextInt();
	sc.nextLine();
	String[][] atletas = new String[n][4];
	double mejorTiempo = Double.MAX_VALUE;
	int indiceMejor = -1;
	for (int i = 0; i < n; i++) {
		System.out.println("\nAtleta " + (i + 1));
		System.out.print("Nombre: ");
		atletas[i][0] = sc.nextLine();
		System.out.print("Apellido: ");
		atletas[i][1] = sc.nextLine();
		System.out.print("Especialidad (100 m, 200 m, 400 m...): ");
		atletas[i][2] = sc.nextLine();
		System.out.print("Tiempo registrado (segundos): ");
		atletas[i][3] = sc.nextLine();
		double tiempo = Double.parseDouble(atletas[i][3]);
		if (tiempo < mejorTiempo) {
			mejorTiempo = tiempo;
			indiceMejor = i;
		}
	}
	System.out.println("\n  ------------- TABLA DE ATLETAS --------------");
	System.out.printf("%-10s %-12s %-12s %-10s\n","Nombre", "Apellido", "Especialidad", "Tiempo(s)");
	for (int i = 0; i < n; i++) {
		if (i == indiceMejor) {
		System.out.printf("%-10s %-12s %-12s %-10s  <-- Mejor tiempo\n", atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);
		} else {
			System.out.printf("%-10s %-12s %-12s %-10s\n", atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);
		}
	}
	System.out.println("\nEl mejor tiempo fue: " + mejorTiempo + " segundos");
	System.out.println("Atleta: " + atletas[indiceMejor][0] + " " + atletas[indiceMejor][1]);
	}
}