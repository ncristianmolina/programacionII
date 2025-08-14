import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el numero del ejercicio: ");
        int opcion = teclado.nextInt();  // Definimos la variable opcion

        switch (opcion) {
            case 1:
                ejercicio1();
                break;

            case 2:
                ejercicio2();
                break;

            case 3:
                ejercicio3(teclado);  // Pasamos teclado como parámetro
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    // Método para el ejercicio 1
    public static void ejercicio1() {
        // Creación de variables
        int numInt = 5;
        double numDouble = 5.5;
        char numChar = 'A';

        // Mostrar los valores de las variables
        System.out.println("Valor de numInt: " + numInt);
        System.out.println("Valor de numDouble: " + numDouble);
        System.out.println("Valor de numChar: " + numChar);

        // Suma numInt + numDouble
        double suma = numInt + numDouble;
        System.out.println("La suma de numInt + numDouble es: " + suma);

        // Diferencia numDouble - numInt
        double diferencia = numDouble - numInt;
        System.out.println("La diferencia de numDouble - numInt es: " + diferencia);

        // Valor numérico del carácter en numChar
        int valorNumChar = numChar;  // Convertimos el char a su valor numérico
        System.out.println("El valor numérico del carácter numChar es: " + valorNumChar);
    }

    // Método para el ejercicio 2
    public static void ejercicio2() {
        // Creación de variables
        int numX = 652;
        int numY = 480;
        double numN = 3581.3;
        double numM = 147.24;

        // Mostrar los valores de las variables
        System.out.println("El numero entero es: " + numX);
        System.out.println("El numero entero es: " + numY);
        System.out.println("El numero double es: " + numN);
        System.out.println("El numero double es: " + numM);

        // Operaciones entre los valores
        double suma = numX + numM;
        System.out.println("La suma entre un numero entero= " + numX + " y un double=" + numM + " es: " + suma);

        double resta = numY - numN;
        System.out.println("La resta entre un numero entero= " + numY + " y un double=" + numN + " es: " + resta);

        double dividir = numY / numM;
        System.out.println("La división entre un numero entero= " + numY + " y un double=" + numM + " es: " + dividir);

        double multiplicar = numX * numM;
        System.out.println("La multiplicación entre un numero entero= " + numX + " y un double=" + numM + " es: " + multiplicar);
    }

    // Método para el ejercicio 3
    public static void ejercicio3(Scanner teclado) {
        // Realizar un programa Java que declare una variable entera N y se le asigne
        // un valor elegido por el usuario. A continuación escribe las instrucciones para
        // que el programa realice lo siguiente: incrementar N en 77, reducir su valor a 3,
        // duplicar su valor.

        System.out.println("Ingrese un numero entero: ");
        int dato = teclado.nextInt(); // Usamos el objeto Scanner pasado como parámetro
        System.out.println("Ingresaste el numero: " + dato);

        // Incrementar en 77
        int incremento = dato + 77;
        System.out.println("Incrementado en 77: " + incremento);

        // Reducir a 3
        int reducido = incremento - 3;
        System.out.println("Reducido en 3: " + reducido);

        // Duplicar su valor
        int duplicado = reducido * 2;
        System.out.println("El valor reducido duplicado es: " + duplicado);
    }
}
