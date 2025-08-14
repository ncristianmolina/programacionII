import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\nIngrese el numero del ejercicio (0 para salir): ");
            System.out.println("1 - Ejercicio 1");
            System.out.println("2 - Ejercicio 2");
            System.out.println("3 - Ejercicio 3");
            System.out.println("4 - Ejercicio 4");
            System.out.println("5 - Ejercicio 5");
            System.out.println("6 - Ejercicio 6");
            int opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3(teclado);
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 6:
                    ejercicio6(teclado);
                    break;
                case 0:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }

        teclado.close();
    }

    // Ejercicio 1
    public static void ejercicio1() {
        int numInt = 5;
        double numDouble = 5.5;
        char numChar = 'A';

        System.out.println("Valor de numInt: " + numInt);
        System.out.println("Valor de numDouble: " + numDouble);
        System.out.println("Valor de numChar: " + numChar);

        double suma = numInt + numDouble;
        System.out.println("La suma de numInt + numDouble es: " + suma);

        double diferencia = numDouble - numInt;
        System.out.println("La diferencia de numDouble - numInt es: " + diferencia);

        int valorNumChar = numChar;
        System.out.println("El valor numérico del carácter numChar es: " + valorNumChar);
    }

    // Ejercicio 2
    public static void ejercicio2() {
        int numX = 652;
        int numY = 480;
        double numN = 3581.3;
        double numM = 147.24;

        System.out.println("El numero entero es: " + numX);
        System.out.println("El numero entero es: " + numY);
        System.out.println("El numero double es: " + numN);
        System.out.println("El numero double es: " + numM);

        double suma = numX + numM;
        System.out.println("La suma entre un numero entero= " + numX + " y un double=" + numM + " es: " + suma);

        double resta = numY - numN;
        System.out.println("La resta entre un numero entero= " + numY + " y un double=" + numN + " es: " + resta);

        double dividir = numY / numM;
        System.out.println("La división entre un numero entero= " + numY + " y un double=" + numM + " es: " + dividir);

        double multiplicar = numX * numM;
        System.out.println("La multiplicación entre un numero entero= " + numX + " y un double=" + numM + " es: " + multiplicar);
    }

    // Ejercicio 3
    public static void ejercicio3(Scanner teclado) {
        System.out.println("Ingrese un numero entero: ");
        int dato = teclado.nextInt();
        System.out.println("Ingresaste el numero: " + dato);

        int incremento = dato + 77;
        System.out.println("Incrementado en 77: " + incremento);

        int reducido = incremento - 3;
        System.out.println("Reducido en 3: " + reducido);

        int duplicado = reducido * 2;
        System.out.println("El valor reducido duplicado es: " + duplicado);
    }

    // Ejercicio 4
    public static void ejercicio4() {
        int A = 1, B = 2, C = 3, D = 4;
        System.out.println("Valores iniciales: A=" + A + " B=" + B + " C=" + C + " D=" + D);

        int tempB = B; // Guardamos B temporalmente
        B = C;
        C = A;
        A = D;
        D = tempB;

        System.out.println("Valores modificados: A=" + A + " B=" + B + " C=" + C + " D=" + D);
    }

    // Ejercicio 5
    public static void ejercicio5() {
        int A = 7; // Puedes asignar cualquier valor
        System.out.println("El numero es: " + A);
        if (A % 2 == 0) {
            System.out.println("El numero es par.");
        } else {
            System.out.println("El numero es impar.");
        }
    }

    // Ejercicio 6
    public static void ejercicio6(Scanner teclado) {
        System.out.println("Ingrese un numero entero: ");
        int B = teclado.nextInt();
        System.out.println("Ingresaste el numero: " + B);

        if (B >= 0) {
            System.out.println("El numero es positivo.");
        } else {
            System.out.println("El numero es negativo.");
        }
    }
}
