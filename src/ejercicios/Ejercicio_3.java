package ejercicios;

import java.util.Scanner;

public class Ejercicio_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Introduce un caracter: ");
		Scanner input = new Scanner(System.in);
		char car = input.next().charAt(0);
		
		if (Character.isUpperCase(car)) {
			System.out.println("Es mayuscula");
		}else {
			System.out.println("Es minuscula");
		}
		input.close();
	}

}
