package ejercicios;

import java.util.Scanner;

public class Ejercicio_12 {

	public static void main(String[] args) {
		// 12) Construir un programa utilizando las sentencias if-else anidadas, que pide el peso y la altura, 
		//calcule el índice de masa corporal de una persona (IMC = peso [kg] / altura2 [m]) e indique el estado 
		//en el que se encuentra esa persona en función del valor de IMC: (*Las magnitudes no son valores enteros)
		//Valor de IMC Diagnóstico
		//< 16 Criterio de ingreso en hospital
		//de 16 a 17 infrapeso
		//de 17 a 18 bajo peso
		//de 18 a 25 peso normal (saludable)
		//de 25 a 30 sobrepeso (obesidad de grado I)
		//de 30 a 35 sobrepeso crónico (obesidad de grado II)
		//de 35 a 40 obesidad premórbida (obesidad de grado III)
		//>40 obesidad mórbida (obesidad de grado IV)
		
		System.out.println("Introduce tu peso en kg");
		Scanner input = new Scanner(System.in);
		double peso = input.nextDouble();
		System.out.println("Introduce tu altura en m");
		double altura = input.nextDouble();
		double imc = peso/(altura*altura);
		System.out.println("Su IMC es de: " + imc);
		if (imc<16) {
			System.out.println("Criterio de ingreso en hospital");
		} else if (imc>=16 && imc<=17) {
			System.out.println("Infrapeso");
		} else if (imc>17 && imc<=18) {
			System.out.println("Bajo peso");
		} else if (imc>18 && imc<=25) {
			System.out.println("Peso normal");
		} else if (imc>25 && imc<=30) {
			System.out.println("Sobrepeso");
		} else if (imc>30 && imc<=35) {
			System.out.println("Sobrepeso crónico");
		} else if (imc>35 && imc<=40) {
			System.out.println("Obesidad premórbida");
		} else if (imc>40) {
			System.out.println("Obesidad mórbida");
		}
		
		
		
		input.close();
	}

}
