package es.daw.calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

// Calculadora por consola
public class Calculadora {

    private static final int OPCION_SUMAR = 1;
    private static final int OPCION_RESTAR = 2;
    private static final int OPCION_MULTIPLICAR = 3;
    private static final int OPCION_DIVIDIR = 4;
    private static final int OPCION_POTENCIA = 5;
    private static final int OPCION_RAIZ = 6;
    private static final int OPCION_SENO = 7;
    private static final int OPCION_COSENO = 8;
    private static final int OPCION_CELSIUS_A_FAHRENHEIT = 9;
    private static final int OPCION_FAHRENHEIT_A_CELSIUS = 10;
    private static final int OPCION_KM_A_MILLAS = 11;
    private static final int OPCION_MILLAS_A_KM = 12;
    private static final int OPCION_KG_A_LIBRAS = 13;
    private static final int OPCION_LIBRAS_A_KG = 14;
    private static final int OPCION_SALIR = 15;

    private static final String[] NOMBRE_OPCION = { "Sumar", "Restar", "Multiplicar", "Dividir", "Potencia",
            "Raiz cuadrada", "Seno (grados)", "Coseno (grados)", "Celsius a Fahrenheit", "Fahrenheit a Celsius",
            "Kilometros a millas", "Millas a kilometros", "Kilogramos a libras", "Libras a kilogramos", "Salir" };

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            while (true) {
                mostrarMenu();
                try {
                    System.out.print("Elige una opcion: ");
                    int opcion = teclado.nextInt();

                    if (opcion == OPCION_SALIR) {
                        System.out.println("Gracias por usar la calculadora");
                        return;
                    }

                    switch (opcion) {
                        case OPCION_SUMAR:
                        case OPCION_RESTAR:
                        case OPCION_MULTIPLICAR:
                        case OPCION_DIVIDIR:
                        case OPCION_POTENCIA:
                            System.out.println(operarConDosNumeros(opcion, teclado));
                            break;
                        case OPCION_RAIZ:
                        case OPCION_SENO:
                        case OPCION_COSENO:
                        case OPCION_CELSIUS_A_FAHRENHEIT:
                        case OPCION_FAHRENHEIT_A_CELSIUS:
                        case OPCION_KM_A_MILLAS:
                        case OPCION_MILLAS_A_KM:
                        case OPCION_KG_A_LIBRAS:
                        case OPCION_LIBRAS_A_KG:
                            System.out.println(operarConUnNumero(opcion, teclado));
                            break;
                        default:
                            System.out.println("Opcion no valida. Prueba otra vez.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: debes escribir un numero valido (usa coma o punto segun tu configuracion).");
                    teclado.nextLine();
                }

            }
        }
    }

    // Muestra el menú con todas las opciones numeradas
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("======================================");
        System.out.println("       CALCULADORA SUPER TOTAL");
        System.out.println("======================================");

        for (int i = 0; i < NOMBRE_OPCION.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRE_OPCION[i]);
        }
    }

    // Muestra un mensaje y lee un número por teclado
    public static double leerNumero(Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        return teclado.nextDouble();
    }

    // Pide dos números, hace la operación y devuelve el mensaje con el resultado
    public static String operarConDosNumeros(int opcion, Scanner teclado) {
        double primero = leerNumero(teclado, "Escribe el primer numero: ");
        double segundo = leerNumero(teclado, "Escribe el segundo numero: ");
        double resultado = calcular(opcion, primero, segundo);
        return "El resultado final es: " + resultado;
    }

    // Pide un número, hace la operación y devuelve el mensaje con el resultado
    public static String operarConUnNumero(int opcion, Scanner teclado) {
        double primero = leerNumero(teclado, "Escribe el valor: ");
        double resultado = calcular(opcion, primero, 0);
        return mensajeResultado(opcion, primero, resultado);
    }

    // Construye el mensaje del resultado para las operaciones de un solo número
    public static String mensajeResultado(int opcion, double primero, double resultado) {
        switch (opcion) {
            case OPCION_RAIZ:
                return "La raiz es: " + resultado;
            case OPCION_SENO:
                return "El seno de " + primero + " grados es " + resultado;
            case OPCION_COSENO:
                return "El coseno de " + primero + " grados es " + resultado;
            case OPCION_CELSIUS_A_FAHRENHEIT:
                return primero + " Celsius son " + resultado + " Fahrenheit";
            case OPCION_FAHRENHEIT_A_CELSIUS:
                return primero + " Fahrenheit son " + resultado + " Celsius";
            case OPCION_KM_A_MILLAS:
                return primero + " kilometros son " + resultado + " millas";
            case OPCION_MILLAS_A_KM:
                return primero + " millas son " + resultado + " kilometros";
            case OPCION_KG_A_LIBRAS:
                return primero + " kilogramos son " + resultado + " libras";
            case OPCION_LIBRAS_A_KG:
                return primero + " libras son " + resultado + " kilogramos";
            default:
                return "";
        }
    }

    // Calcula el resultado según la opción
    public static double calcular(int opcion, double primero, double segundo) {
        switch (opcion) {
            case OPCION_SUMAR:
                return sumar(primero, segundo);
            case OPCION_RESTAR:
                return restar(primero, segundo);
            case OPCION_MULTIPLICAR:
                return multiplicar(primero, segundo);
            case OPCION_DIVIDIR:
                return dividir(primero, segundo);
            case OPCION_POTENCIA:
                return potencia(primero, segundo);
            case OPCION_RAIZ:
                return raizCuadrada(primero);
            case OPCION_SENO:
                return seno(primero);
            case OPCION_COSENO:
                return coseno(primero);
            case OPCION_CELSIUS_A_FAHRENHEIT:
                return celsiusAFahrenheit(primero);
            case OPCION_FAHRENHEIT_A_CELSIUS:
                return fahrenheitACelsius(primero);
            case OPCION_KM_A_MILLAS:
                return kilometrosAMillas(primero);
            case OPCION_MILLAS_A_KM:
                return millasAKilometros(primero);
            case OPCION_KG_A_LIBRAS:
                return kilogramosALibras(primero);
            case OPCION_LIBRAS_A_KG:
                return librasAKilogramos(primero);
            default:
                return 0;
        }
    }

    // Suma dos números
    public static double sumar(double primero, double segundo) {
        return primero + segundo;
    }

    // Resta el segundo número al primero
    public static double restar(double primero, double segundo) {
        return primero - segundo;
    }

    // Multiplica dos números
    public static double multiplicar(double primero, double segundo) {
        return primero * segundo;
    }

    // Divide el primer número entre el segundo
    public static double dividir(double primero, double segundo) {
        // Evita división entre cero
        if (segundo == 0) {
            return 0;
        }
        return primero / segundo;
    }

    // Eleva el primer número al segundo
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    // Raíz cuadrada de un número
    public static double raizCuadrada(double numero) {
        return Math.sqrt(Math.abs(numero));
    }

    // Seno de un ángulo en grados
    public static double seno(double grados) {
        return Math.sin(Math.toRadians(grados));
    }

    // Coseno de un ángulo en grados
    public static double coseno(double grados) {
        return Math.cos(Math.toRadians(grados));
    }

    // Convierte grados Celsius a Fahrenheit
    public static double celsiusAFahrenheit(double celsius) {
        return celsius * 1.8 + 32;
    }

    // Convierte grados Fahrenheit a Celsius
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    // Convierte kilómetros a millas
    public static double kilometrosAMillas(double kilometros) {
        return kilometros / 1.60934;
    }

    // Convierte millas a kilómetros
    public static double millasAKilometros(double millas) {
        return millas * 1.60934;
    }

    // Convierte kilogramos a libras
    public static double kilogramosALibras(double kilogramos) {
        return kilogramos * 2.20462;
    }

    // Convierte libras a kilogramos
    public static double librasAKilogramos(double libras) {
        return libras / 2.20462;
    }
}