import java.util.* ;
class E12 {
	public static void main (String a []) {
	Scanner sc = new Scanner (System.in) ;
	Double ventas [] = new Double [7];
	Double total=0.0, mayor=0.0;
	int diamayor=0;
	for (int i=0; i<7; i++){
		System.out.print ("ingrese la venta del dia " + (i+1) + ": ");
		ventas [i]=sc.nextDouble();
		total+=ventas[i];
	}
	for (int i=0; i<7; i++){
		if (ventas [i] > mayor){
			mayor = ventas [i];
			diamayor=i;
		}
	}
	System.out.println (" ---------- VENTAS DE LA SEMANA ---------- ");
	System.out.println ("venta total: $" + total);
	System.out.println ("dia con mayor venta: dia " + (diamayor +1) + " con $" + mayor);
	sc.close();
	}
}