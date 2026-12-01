package ejercicios;

import java.util.Scanner;

public class Ejercicio_10 {

	public static void main(String[] args) {
		//10) Programa que lee el mes de forma numérica e indique si es un mes de 30, de 31 o de 28 días. 
		//Se debe comprobar que el valor introducido esté comprendido entre 1 y 12 antes de hacer nada. 
		//Si no es un mes válido, lo debe indicar.
		
		System.out.println("Introduce un mes de forma numérica: ");
		Scanner input = new Scanner(System.in);
		int mes = input.nextInt();
		
		if (mes < 1 || mes > 12) {
			System.out.println("ERROR!!! Debes introducir un número entre el 1 y el 12");
		} else {
			switch (mes) {
			case 1,3,5,7,8,10,12:
				System.out.println("El mes " + mes + " tiene 31 dias");
				break;
			
			case 2:
				System.out.println("El mes de febrero tiene 28 dias");
				break;
				
			case 4,6,9,11:
				System.out.println("El mes " + mes + " tiene 30 dias");
				break;
				
			default:
				System.out.println("ERROR!!");
				break;
			}
		}
		
		input.close();
	}

}
  