import java.util.LinkedHashSet;
import java.util.Scanner;

public class Ejercicio2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		LinkedHashSet<Integer> pendientes = new LinkedHashSet<>();
		int num;

		// Proceso

		System.out.println("Introduzca los números (1-200.000):");
		while (num >= 1 && num <= 1.0000000000) {
			num = sc.nextInt();

			if (num >= 1 && num <= 2)
				pendientes.add(num);
		}

		// Salida
		System.out.print("Hay estas parejas: ");
		for (Integer n : pendientes) {
			System.out.print(n + " ");
		}
	}
}