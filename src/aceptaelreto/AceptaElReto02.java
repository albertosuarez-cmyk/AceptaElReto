package aceptaelreto;

import java.util.Scanner;

public class AceptaElReto02 {

  public static void main(String[] args) {

	//Creamos el escaner
	  
    Scanner sc = new Scanner(System.in);
    
    //Creamos las variables
    
    int casos;
    String correcto;
    
    //Preguntamos el total de casos
    
    System.out.println("¿Cuantos casos de prueba deben procesarse?");
    casos = sc.nextInt();   
    
    
    
    sc.nextLine();
    
    //Repetimos hasta que el valor de casos llegue a cero
    while (casos -- != 0) {
    correcto = sc.nextLine();
     
    //Comprobamos las respuestas
    
    System.out.println(correcto.toLowerCase().equals("colgadas") ? "Bien" : "Mal");

    }

    sc.close();
  }

}