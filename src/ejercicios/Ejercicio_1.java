package ejercicios;

import java.util.Scanner;

public class Ejercicio_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Introduce un número: ");
		Scanner input = new Scanner(System.in);
		int num = input.nextInt();
		
		if (num % 2 == 0) {
			System.out.println("El número " + num + " es par.");
		}else {
			System.out.println("El número " + num + " es impar.");
		}
		input.close();
	}

}
