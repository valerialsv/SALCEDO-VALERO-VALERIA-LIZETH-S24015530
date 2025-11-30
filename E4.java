import java.util.* ;
class E4{
	public static void main(String a[]){
	Scanner sc=new Scanner(System.in);
	int opc;
	float saldo=5000, mr;
		do{	
			System.out.println("------------ CAJERO --------------");
			System.out.println("saldo disponible: $" + saldo);
			System.out.println("ingrese el monto a retirar: ");
			mr=sc.nextFloat();
				if (mr>saldo)
					System.out.print("saldo insuficiente");
				else{
					saldo=saldo-mr;
					System.out.println("operación realizada \nsaldo disponible: " + saldo);
				}
			System.out.println("¿desea continuar? 1. sí / 2. no");
			opc=sc.nextInt();
		} while(opc==1);
	}
}