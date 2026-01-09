import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Inicio
		HashMap<Integer, Integer> reyes = new HashMap<>();
		String numero;
		String nombres;
		Integer contador;

//Pedimos al ususario el número y los nombres
		System.out.println("Introduce el número y los nombres: ");
		numero = sc.nextLine();
		nombres = sc.nextLine();

//Recorremos la cadena de caracteres 
		for (int i = 0; i < nombres.length(); i++) {
			contador = Character.getNumericValue(numero.charAt(i));

			if (reyes.containsKey(nombres)) {
				reyes.put(contador, reyes.get(nombres));
			} else {
				reyes.put(contador, contador);
			}
//Salida
			for (Map.Entry<Integer, Integer> par : reyes.entrySet()) {
				System.out.println(par.getKey() + par.getValue());
			}
		}
	}

}
