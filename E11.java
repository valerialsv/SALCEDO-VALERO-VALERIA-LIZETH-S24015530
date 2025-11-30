import java.util.* ;
class E11{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int num[]=new int[8];
	int a, b=0;
		for (int i=0; i<8; i++){	
		System.out.print("escriba el número " + (i+1) + ": ");
		num[i]=sc.nextInt();
		}
		System.out.println("ingrese el número que desea buscar: ");
		a=sc.nextInt();
		for (int i=0; i<num.length; i++){
			if (num[i]==a)
				b=1;
		}
			if(b==1)
				System.out.println("el número existe");
			else
				System.out.println("el número no existe");
		sc.close();
	}
}