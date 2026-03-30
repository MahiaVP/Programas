import java.util.Scanner; 

public class encuesta { 
	public static void main(String args[]){ 
		Scanner leer = new Scanner(System.in); 
		System.out.println("¿Qué libro de Harry Potter eres según tus gustos musicales?\n\n1. ¿Con cual de estos géneros conectas más?\n 1) Clásica\n 2) Pop\n 3) Rock\n 4) Ninguna de las anteriores"); 
		byte sum = 0; 
		sum = (byte)(sum + leer.nextByte()*3); 
		System.out.println("2. Prefieres escuchar música en un idioma diferente a tu primer lengua?\n 1) Si\n 2) No\n 3) Indiferente"); 
		sum = (byte)(sum + leer.nextByte()*2); 
		System.out.println("3. ¿Qué ritmo te gusta más?\n 1) Lento\n 2) Moderado\n 3) Movido\n 4)Mixto\n 5) Cualquiera"); 
		sum = (byte) (sum + leer.nextByte()*2); 
		System.out.println("4. Si tus amigos describieran tu gusto musical, ¿qué dirían?\n 1) Excelente gusto musical\n 2) Buen gusto musical\n 3) Normal\n 4) Peor gusto musical"); 
		sum = (byte)(sum+leer.nextByte()); 
		System.out.println("5. ¿Qué prefieres?\n 1) Banda/Grupo\n 2) Duetos\n 3) Solistas\n 4) No hay preferencia"); 
		sum = (byte)(sum + leer.nextByte()*4); 
		byte prom = (byte)(sum/5);
		if(prom>3){
			prom=(byte)(prom+5);
		} 
		
		if(prom>14){
			System.out.println("Eres: Harry Potter y las Reliquias de la Muerte");
		}else if(prom>12){
			System.out.println("Eres: Harry Potter y el Príncipe Mestizo");
		}else if(prom>10){
			System.out.println("Eres: Harry Potter y la Orden del Fénix");
		}else if(prom>8){
			System.out.println("Eres: Harry Potter y el Cáliz de Fuego");
		}else if(prom>6){
			System.out.println("Eres: Harry Potter y el Prisionero de Azkaban");
		}else if(prom>4){
			System.out.println("Eres: Harry Potter y la Cámara Secreta");
		}else{
			System.out.println("Eres: Harry Potter y la Piedra Filosofal");
		}
	}
}