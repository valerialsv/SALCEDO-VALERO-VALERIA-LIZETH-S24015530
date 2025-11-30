import java.util.* ;
class E13{
	public static void main (String a []){
	Scanner sc= new Scanner (System.in);
	int [] [] alumnos = new int [3] [4];
	System.out.println ("\nregistra los datos de los estudiantes\n");
	System.out.println ("NIVELES: \n0=basico, \n1=medio, \n2=perfeccionamiento\n");
	System.out.println ("\nIDIOMAS: \n0=ingles, \n1=frances, \n2=aleman, \n3=ruso\n");
		for (int i =0; i<12; i++) {
			System.out.println ("estudiante " + (i+1));
			int nivel;
			do{ 
				System.out.print ("ingrese el nivel (0-2): ");
				nivel=sc.nextInt();
			} while (nivel<0 || nivel >2);
			int idioma;
			do {
				System.out.print ("ingrese el idioma (0-3): ");
				idioma=sc.nextInt();
			} while (idioma <0 || idioma >3);
			alumnos [nivel] [idioma]++;
			System.out.println ();
		}
		System.out.println ("\n -------- MATRIZ DE ESTUDIANTES -------- ");
		for (int i=0; i<3; i++){
			for (int j=0; j<4; j++){
				System.out.print (alumnos [i][j] + "\t");
			}
			System.out.println ();
		}
	}
}
