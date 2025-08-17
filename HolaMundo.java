package com.mycompany.pruebadeinstalacion;

import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {
        // Mensajes propios de HolaMundo
        System.out.println("Ejercicio 2");
        System.out.println("Hello Java");
        System.out.println("jujua");

        // Llamadas a las otras clases
        Alumno.alumno();
        IngresoDatos.pedidoDatos();
        OperacionesBasicas.operaciones();
        MensajeConEscape.mensaje();
        DivisionDecimales.divisiones();
    }
}

// Clase Alumno 
class Alumno {
    public static void alumno() {
        String nombre = "Hugo";
        int edad = 39;
        double altura = 1.69;
        boolean estudiante = true;
        
        System.out.println("\nEjercicio 3");
        System.out.println("=== Datos del Alumno ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("¿Es estudiante?: " + estudiante);
    }
}

// Clase IngresoDatos sin main, con un método estático
class IngresoDatos {
    public static void pedidoDatos() {
        Scanner pd = new Scanner(System.in);
        System.out.println("\nEjercicio 4");
        System.out.println("=== Ingreso de Datos ===");
        System.out.print("Ingrese su nombre: ");
        String nombre = pd.nextLine();// Captura Nombre ingresado

        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(pd.nextLine());// Captura Edad ingresada
        
        System.out.println("=== Ingrese su altura ===");
        double altura = Double.parseDouble(pd.nextLine());// Captura Altura ingresada
        
        
        System.out.println("Hola " + nombre + ", tienes " + edad + " años " + "y tienes una altura de :" + altura  );
    }
}

// Clase Operacion basicas
class OperacionesBasicas {
    public static void operaciones() {
        Scanner sc = new Scanner(System.in);

        // Solicitar dos números enteros al usuario
         System.out.println("\nEjercicio 5");
        System.out.print("Ingrese el primer número entero: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número entero: ");
        int num2 = sc.nextInt();

        // Operaciones básicas
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;

        // División controlando división por cero
        String division;
        if (num2 != 0) {
            division = String.valueOf(num1 / num2); // división entera
        } else {
            division = "No se puede dividir por 0";
        }

        // Mostrar resultados
        System.out.println("\n=== Resultados ===");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División: " + division);
    }
}


// Clase Mensaje con escape
class MensajeConEscape {
    public static void mensaje() {
        System.out.println("\nEjercicio 6");
        System.out.println("Nombre: Hugo Catalan\nEdad: 39 años\nDirección: \"Calle Santa Fe 123\"");
    }
}

// Clase Divisiones 
 class DivisionDecimales {
    public static void divisiones() {
        Scanner df = new Scanner(System.in);
          System.out.println("\nEjercicio 8");
        System.out.print("Ingrese el primer número: ");
        int num1 = Integer.parseInt(df.nextLine());

        System.out.print("Ingrese el segundo número: ");
         int num2 = Integer.parseInt(df.nextLine());

        // División con decimales
        if (num2 != 0) {
            double resultado = (double) num1 / num2; 
            System.out.println("Resultado de la división decimal: " + resultado);
        } else {
            System.out.println("Error: no se puede dividir por 0.");
        }
    }
}