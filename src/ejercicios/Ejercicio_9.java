package ejercicios;

import java.util.Scanner;

public class Ejercicio_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//9) Programa que lea tres números enteros que contienen hora, minutos y segundos respectivamente,
		//y comprueba si la hora que indican es una hora válida (formato 24h: Minutos y segundos de 0 a 59 y horas de 0 a 23)
		
		int minutos = 0;
		int segundos = 0;
		
		System.out.println("Introduce un numero de horas: ");
		Scanner input = new Scanner (System.in);
		int horas = input.nextInt();
		
		if (horas>=24) {
			System.out.println("Debes introducir un numero de horas menor a 24");
		}
		else {
			System.out.println("Introduce un numero de minutos: ");
			minutos = input.nextInt();
		}
		if (minutos>=60) {
			System.out.println("Debes introducir un numero de minutos menor a 60");
		}
		else {
			System.out.println("Introduce un numero de segundos: ");
			segundos = input.nextInt();
		}
		if (segundos>=60) {
			System.out.println("Debes introducir un numero de segundos menor a 60");
		}
		else {
			System.out.println("Los numeros introducidos son validos para un reloj de formato 24h:  " + horas + "h " + minutos + "m " + segundos + "s");
		}
		
		
		input.close();		
	}

}

