import java.util.* ;
class E14{
 	public static void main (String a []){
	Scanner sc = new Scanner (System.in);
	String [] empleados = new String [4];
	double [] [] sueldos = new double [4] [3];
	double [] totales = new double [4];
	for (int i=0; i<4; i++){
		System.out.print ("ingrese el nombre del empleado " + (i+1) +  ": ");
		empleados [i] =sc.nextLine();
		for (int j=0; j<3; j++){
			System.out.print ("ingrese el sueldo del mes " + (j+1) + ": ");
			sueldos [i] [j]= sc.nextDouble();
			totales [i] += sueldos [i] [j];
		}
		sc.nextLine();
		System.out.println();
	}
	System.out.println ("\n total de sueldos por empleados: ");
	double totalgeneral=0;
	for (int i=0; i<4; i++){
		System.out.println (empleados [i] + ": $" + totales[i]);
		totalgeneral += totales [i];
	}
	System.out.println ("\n total pagado en 3 meses a todos los empleados: $" + totalgeneral);
	double mayor=totales [0];
	int posmayor=0;
	for (int i=1; i<4; i++){
		if (totales[i] > mayor){
			mayor = totales [i];
			posmayor=i;
		}
	}
	System.out.println ("\n empleado con mayor ingreso acumulado: " + empleados [posmayor] + " con $" + mayor);
	}
}