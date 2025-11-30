import java.util.* ;
class E15{
	public static void main (String a []) {
	Scanner sc = new Scanner (System.in);
	String [] paises = new String [4];
	double [] [] temp = new double [4] [3];
	double [] medias = new double [4];
	for (int i=0; i<4; i++){
		System.out.print ("ingrese el nombre del pais " + (i+1) + ": ");
		paises [i] =sc.nextLine();
		for (int j=0; j<3; j++){
			System.out.print ("temperatura del mes " + (j+1) + ": ");
			temp [i][j]=sc.nextDouble();
			medias[i] += temp [i] [j];
		}
		medias [i]/=3;
		sc.nextLine();
		System.out.println();
	}
	System.out.println ("\n TEMPRATURAS REGISTRADAS: ");
	for (int i=0; i<4; i++){
		System.out.print (paises[i] + ": ");
		for (int j=0; j<3; j++){
			System.out.print(temp [i] [j] + " ");
		}
		System.out.println ();
	}
	System.out.println("\nTEMPERATURA MEDIA TRIMESTRAL:");
	for (int i = 0; i < 4; i++) {
		System.out.println(paises[i] + ": " + medias[i]);
	}
	double mayor = medias[0];
	int pos = 0;
	for (int i = 1; i < 4; i++) {
		if (medias[i] > mayor) {
			mayor = medias[i];
			pos = i;
		}
	}
	System.out.println("\npaís con la mayor temperatura media trimestral: " + paises[pos] + " con " + mayor);
	}
}