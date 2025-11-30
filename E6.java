import java.util.* ;
public class E6{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		double calif,a=0, ap=0, r=0,prom;
		for(int i=0;i<5;i++){
		System.out.println("ingrese las calificaciones");
		calif=sc.nextInt();
		a=a+calif;
		if (calif>=6)
			ap++;
		else 
			r++;
		}
	System.out.println("la cantidad de alumnos aprobados fueron: "+ap);
	System.out.println("la cantidad de alumnos reprobados fueron: " +r);
	prom=a/5;
	System.out.println("el promedio es: " +prom);
	}
}
