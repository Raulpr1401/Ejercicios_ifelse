package ejercicios;

import java.util.Scanner;

public class Ejercicio_11 {

	public static void main(String[] args) {
		//11) Programa que pide dos cadenas de texto por teclado. El programa nos indicará si son exactamente iguales,
		//si son iguales, aunque haya diferencia entre mayúsculas y minúsculas, o si no son iguales, mostrando un único
		//mensaje (Métodos equals y equalsIgnoreCase de la clase String)
		
		System.out.println("Introduce la primera palabra");
		Scanner input = new Scanner(System.in);
		String palabra1 = input.nextLine();
		System.out.println("Introduce la segunda palabra");
		String palabra2 = input.nextLine();
		
		if (palabra1.equals(palabra2)) {
			System.out.println("Son exactamente iguales");
		} else if (palabra1.equalsIgnoreCase(palabra2)) {
			System.out.println("Son iguales ignorando si es mayúscula");
		} else {
			System.out.println("Son diferentes");
		}

		input.close();

	}

}
