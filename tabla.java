import java.util.Scanner;

public class tabla {
	public static void main (String args[]) {
		Scanner leer = new Scanner(System.in);
		System.out.println("Ingresa tu nombre: ");
		String name = leer.nextLine();
		System.out.println("Ingresa un número: ");
		int num = leer.nextInt();
		System.out.println(name+", la tabla del " +num+" es:\n " +num+" x 1 = "+num);
		int multi = num * 2;
		System.out.println(" "+num+ " x 2 = "+multi);
		multi = num * 3;
		System.out.println(" "+num+ " x 3 = "+multi);
		multi = num * 4;
		System.out.println(" "+num+ " x 4 = "+multi);
		multi = num * 5;
		System.out.println(" "+num+ " x 5 = "+multi);
		multi = num * 6;
		System.out.println(" "+num+ " x 6 = "+multi);
		multi = num * 7;
		System.out.println(" "+num+ " x 7 = "+multi);
		multi = num * 8;
		System.out.println(" "+num+ " x 8 = "+multi);
		multi = num * 9;
		System.out.println(" "+num+ " x 9 = "+multi);
		multi = num * 10;
		System.out.println(" "+num+ " x 10 = "+multi);
	}
}