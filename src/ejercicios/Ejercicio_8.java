package ejercicios;

import java.util.Scanner;

public class Ejercicio_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//8) Programa que pide 3 números enteros por teclado, y me muestra solo el mayor de todos.
		
		System.out.println("Introduce TRES números: ");
		Scanner input = new Scanner(System.in);
		int mayor = input.nextInt();
		int num2 = input.nextInt();
		int num3 = input.nextInt();
		
		if (mayor < num2) {
			mayor = num2; 
		}
		if (mayor < num3) {
			mayor = num3;
		}
		System.out.println("El número mayor es: " + mayor);
		
		input.close();
	}

}
