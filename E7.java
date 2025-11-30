import java.util.* ;
class E7{
	public static void main(String a[]){
	Scanner sc=new Scanner(System.in);
	int num;
	System.out.println("Ingrese el numero de la tabla de multiplicar que desea: ");
	num=sc.nextInt();
		for (int i=1; i<=10; i++){
			System.out.println(num+"*"+i+"="+(num*i));
		}
	}
}