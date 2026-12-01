package ejercicios;

import java.util.Scanner;

public class Ejercicio_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Introduce un número: ");
		Scanner input = new Scanner(System.in);
		int num = input.nextInt();
		
		if (num % 10 == 0) {
			System.out.println("El número " + num + " es multiplo de 10.");
		}else {
			System.out.println("El número " + num + " no es multiplo de 10");
		}
		input.close();
	}

}
