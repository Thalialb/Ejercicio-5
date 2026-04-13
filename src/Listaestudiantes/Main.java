package Listaestudiantes;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hola mundo");
        IngresarEstudiantes();
        
        
    }
    
    public static void IngresarEstudiantes() {
    	
        
        try {
        	System.out.println("Prueba 2");
        	Scanner sc = new Scanner(System.in);
            ArrayList<String> estudiantes = new ArrayList<>();
            String nombre;
            
            System.out.println("REGISTRO DE ESTUDIANTES");
            
            // Bucle para ingresar nombres
            while (true) {
                System.out.print("Ingrese nombre del estudiante (o 'salir' para terminar): ");
                nombre = sc.nextLine();
                
                if (nombre.equalsIgnoreCase("salir")) {
                    break;
                }
                
                if (!nombre.matches("[a-zA-Z]+")) {
                	 throw new IllegalArgumentException("Solo se permiten letras");
                } 
                
                estudiantes.add(nombre);
            }
            
            // Mostrar lista
            System.out.println("\nLista de estudiantes:");
            for (String est : estudiantes) {
                System.out.println("- " + est);
            }
            
            sc.close();
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        	
    }
}