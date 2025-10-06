package aceptaelreto;

import java.util.Scanner;

public class AceptaElReto01 {

	public static void main(String[] args) {
		
		//Create the scanner
		
		Scanner sc = new Scanner(System.in);
		
		//Create the variables
		
		int casa;
		String direccion;
		
		//Question the house
		
		System.out.println("¿Cual es el numero de la casa?");
		casa = sc.nextInt();
		
		//Calculate
		
		direccion = (casa %2 == 0) ? "Su casa esta a la derecha" : "Su casa esta a la izquierda" ;
		
		//Answer the question
		
		System.out.println(direccion);
		}
	}

