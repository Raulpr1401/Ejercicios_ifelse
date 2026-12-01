package ejercicios;

import java.util.Scanner;

public class Ejercicio_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Introduce DOS caracteres: ");
		Scanner input = new Scanner(System.in);
		char car1 =input.next().charAt(0);
		char car2 =input.next().charAt(0);
		//SI SON IGUALES
		if(car1 == car2) {
			//MAYUSCULAS
			if ((Character.isUpperCase(car1)) && (Character.isUpperCase(car2))) {
				System.out.println("Son mayusculas");
			} else {
				System.out.println("Son minusculas");
			}
		}else {
			System.out.println("son distintas");
		}

		input.close();
	}

}
