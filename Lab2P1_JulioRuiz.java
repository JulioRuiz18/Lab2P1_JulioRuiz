
package lab2p1_julioruiz;
import java.util.Scanner;

public class Lab2P1_JulioRuiz {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("MENU");
            System.out.println("1.-Dividir sin dividir");
            System.out.println("2.-Suma de digitos");
            System.out.println("3.-Es PRIMO?");
            System.out.println("4.-Salir");
            opcion = entrada.nextInt();

            if (opcion == 1) {
                int siono = 1;
                while (siono != 0) {
                    System.out.println("Ingresa el dividendo:");
                    int num1 = entrada.nextInt();
                    System.out.println("Ingresa el divisor:");
                    int num2 = entrada.nextInt();
                    int acum = 0;
                    int cont = 0;
                    if (num2 > num1) {
                        System.out.println("El divisor no puede ser mayor que el dividendo");
                    } else {
                        while (acum <= num1) {
                            acum = acum + num2;
                            cont = cont + 1;
                        }
                    }
                    double residuo = num1 % num2;
                    cont = cont - 1;
                    System.out.println("La division es:" + cont);
                    System.out.println("El residuo es:" + residuo);
                    
                    System.out.println("Desea continuar? (1/0)");
                    siono = entrada.nextInt();
                }
            } else if (opcion == 2) {
                int siono = 1;
                while (siono != 0) {
                    System.out.println("Ingrese el numero para sumar sus digitos:");
                    int numero = entrada.nextInt();
                    int suma = 0;
                    while (numero > 0) {
                        int ultimoDigito = numero % 10;
                        suma = suma + ultimoDigito;
                        numero = numero / 10;
                    }
                    System.out.println("La suma de los digitos es: " + suma);
                    
                    System.out.println("Desea continuar? (1/0)");
                    siono = entrada.nextInt();
                }
            } else if (opcion == 3) {
                int siono = 1;
                while (siono != 0) {
                    System.out.println("Ingrese un numero:");
                    int num = entrada.nextInt();
                    if (num > 1) {
                        if (num >= 2 && num <= 3) {
                            System.out.printf("El numero %d es PRIMO%n", num);
                        } else if (num % 2 == 0 || num % 3 == 0) {
                            System.out.printf("El numero %d NO es PRIMO%n", num);
                        } else {
                            System.out.printf("El numero %d es PRIMO%n", num);
                        }
                    }
                    System.out.println("Desea continuar? (1/0)");
                    siono = entrada.nextInt();
                }
            }
        }
    }
}