import java.util.Scanner; 
public class hello{
	public static void main (String args[]) { 
		Scanner leer = new Scanner(System.in);
		System.out.println("Ingresa tu nombre"); 
		String name = leer.nextLine();

		System.out.println(name+" Hola en Java desde corsola"); 		
		System.out.println(name+ "ingresa un numero para la tM");
		byte numero;
		numero = leer.nextByte(); 
		System.out.println("La tabla del "+numero+" es:");
		byte i=0;
		while(numero>=i){
			System.out.println(numero+" X "+i+" = "+(numero*i));
			i=(byte)(i+1);
		}
	}
}