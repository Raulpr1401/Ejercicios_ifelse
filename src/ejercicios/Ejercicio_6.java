package ejercicios;

import java.util.Scanner;

public class Ejercicio_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//6) Programa que lea dos números por teclado y muestre el resultado de la división del primero por el segundo. Antes de realizar la operación,
		//   se debe comprobar que el divisor no es cero, y si es así, indicarlo. Si no es cero realizo la operación y muestro el resultado.
		
		System.out.println("Introduce DOS números: ");
		Scanner input = new Scanner(System.in);
		double num1 = input.nextInt();
		double num2 = input.nextInt();
		
		while (num2 == 0) {
			System.out.println("Introduce un divisor que no sea 0: ");
			//Scanner input = new Scanner(System.in);
			num2 = input.nextInt();
		}
		double num3 = num1 / num2;
		System.out.println("El resultado de la division es: " + num3);
		
		input.close();

		
		
	}

}
