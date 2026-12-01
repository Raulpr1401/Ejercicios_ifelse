package ejercicios;

import java.util.Scanner;

public class Ejercicio_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Introduce DOS caracteres: ");
		Scanner input = new Scanner(System.in);
		char car1 = input.next().charAt(0);
		char car2 = input.next().charAt(0);
		
		if (car1 == car2) {
			System.out.println("Son iguales");
		}else {
			System.out.println("Son diferentes");
		}
		
		input.close();
	}

}
