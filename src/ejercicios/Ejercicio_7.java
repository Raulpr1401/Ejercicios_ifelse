package ejercicios;

import java.util.Scanner;

public class Ejercicio_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Pedir dos números y decir cuál es el mayor o si son iguales. Se debe mostrar un único mensaje.
		
		System.out.println("Introduce DOS números: ");
		Scanner input = new Scanner(System.in);
		int num1 = input.nextInt();
		int num2 = input.nextInt();
		
		if (num1 == num2) {
			System.out.println("Los dos números son iguales.");
		}else if (num1 < num2) {
			System.out.println("El número " + num2 + " es mayor que " + num1 + ".");
		}else {
			System.out.println("El número " + num1 + " es mayor que " + num2 + ".");
		}
		
		input.close();
	}

}
