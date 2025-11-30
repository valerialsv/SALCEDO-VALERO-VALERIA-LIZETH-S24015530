import java.util.* ;
class E1{
	public static void main (String a []){
		Scanner sc= new Scanner (System.in);
		int i=0;
		String [] nombres = new String [10];
		while (i<10){
			System.out.print ("ingrese el nombre " + (i+1) + ": ");
			nombres [i] =sc.nextLine();
			i++;
		}
		System.out.println ("\n======== Lista de nombres ========");
		i=0;
		while (i<10){
			System.out.println (nombres[i]);
			i++;
		}
	}
}