import java.util.Scanner;

public class Funciones {
        public static int suma(int a, int b) {
            return a + b;
        }

        public static void main(String[] args) {
            Scanner leer = new Scanner(System.in);
            System.out.println("Ingrese un numero");
            byte a = leer.nextByte();
            System.out.println("Ingrese otro numero para sumar");
            byte b = leer.nextByte();
            System.out.println("La suma de " + a + " + " + b + " es " + suma(a, b));
        }
}
