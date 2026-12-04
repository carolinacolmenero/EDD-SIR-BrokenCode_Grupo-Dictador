package es.daw.calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Calculadora por consola que ofrece operaciones básicas, trigonometría y
 * conversiones de unidades.
 */
public class Calculadora {

    /**
     * Crea una calculadora.
     */
    public Calculadora() {
    }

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

    private static final String[] NOMBRE_OPCION = {
            "Sumar",
            "Restar",
            "Multiplicar",
            "Dividir",
            "Potencia",
            "Raiz cuadrada",
            "Seno (grados)",
            "Coseno (grados)",
            "Celsius a Fahrenheit",
            "Fahrenheit a Celsius",
            "Kilometros a millas",
            "Millas a kilometros",
            "Kilogramos a libras",
            "Libras a kilogramos",
            "Salir"
    };

    /**
     * Inicia el menú interactivo y procesa opciones hasta que el usuario sale.
     *
     * @param args argumentos de línea de comandos; no se utilizan
     */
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

                    if (opcion >= OPCION_SUMAR && opcion <= OPCION_POTENCIA) {
                        System.out.println(operarConDosNumeros(opcion, teclado));
                    } else if (opcion >= OPCION_RAIZ && opcion <= OPCION_LIBRAS_A_KG) {
                        System.out.println(operarConUnNumero(opcion, teclado));
                    } else {
                        System.out.println("Opcion no valida. Prueba otra vez.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: debes escribir un numero valido.");
                    teclado.nextLine();
                }
            }
        }
    }

    /**
     * Muestra por consola las operaciones disponibles.
     */
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("======================================");
        System.out.println("       CALCULADORA SUPER TOTAL");
        System.out.println("======================================");

        for (int i = 0; i < NOMBRE_OPCION.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRE_OPCION[i]);
        }
    }

    /**
     * Muestra un mensaje y lee un número decimal del flujo indicado.
     *
     * @param teclado fuente desde la que se lee el número
     * @param mensaje texto que se muestra antes de leer
     * @return número leído
     * @throws java.util.InputMismatchException si la siguiente entrada no es numérica
     */
    public static double leerNumero(Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        return teclado.nextDouble();
    }

    /**
     * Lee dos números, calcula la operación seleccionada y crea su mensaje.
     *
     * @param opcion código de la operación que se realizará
     * @param teclado fuente desde la que se leen los operandos
     * @return mensaje con el resultado de la operación
     * @throws java.util.InputMismatchException si alguno de los operandos no es numérico
     */
    public static String operarConDosNumeros(int opcion, Scanner teclado) {
        double primero = leerNumero(teclado, "Escribe el primer numero: ");
        double segundo = leerNumero(teclado, "Escribe el segundo numero: ");
        double resultado = calcular(opcion, primero, segundo);
        return "El resultado final es: " + resultado;
    }

    /**
     * Lee un número, calcula la operación seleccionada y crea su mensaje.
     *
     * @param opcion código de la operación o conversión que se realizará
     * @param teclado fuente desde la que se lee el valor
     * @return mensaje con el resultado de la operación o conversión
     * @throws java.util.InputMismatchException si el valor introducido no es numérico
     */
    public static String operarConUnNumero(int opcion, Scanner teclado) {
        double primero = leerNumero(teclado, "Escribe el valor: ");
        double resultado = calcular(opcion, primero, 0);
        return mensajeResultado(opcion, primero, resultado);
    }

    /**
     * Crea el mensaje correspondiente al resultado de una operación con un número.
     *
     * @param opcion código de la operación o conversión realizada
     * @param primero valor introducido por el usuario
     * @param resultado resultado calculado
     * @return mensaje del resultado, o una cadena vacía si la opción no tiene mensaje
     */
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

    /**
     * Calcula el resultado correspondiente a la opción indicada.
     *
     * @param opcion código de la operación o conversión
     * @param primero primer valor; para operaciones de un solo valor, es el valor de entrada
     * @param segundo segundo valor, cuando la operación lo requiere
     * @return resultado calculado; devuelve {@code 0} si la opción no es válida
     */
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

    /**
     * Suma dos números.
     *
     * @param primero primer sumando
     * @param segundo segundo sumando
     * @return suma de los dos números
     */
    public static double sumar(double primero, double segundo) {
        return primero + segundo;
    }

    /**
     * Resta el segundo número al primero.
     *
     * @param primero número del que se resta
     * @param segundo número que se resta
     * @return diferencia entre el primer y el segundo número
     */
    public static double restar(double primero, double segundo) {
        return primero - segundo;
    }

    /**
     * Multiplica dos números.
     *
     * @param primero primer factor
     * @param segundo segundo factor
     * @return producto de los dos números
     */
    public static double multiplicar(double primero, double segundo) {
        return primero * segundo;
    }

    /**
     * Divide el primer número entre el segundo.
     *
     * @param primero dividendo
     * @param segundo divisor
     * @return cociente, o {@code 0} si el divisor es cero
     */
    public static double dividir(double primero, double segundo) {
        if (segundo == 0) {
            return 0;
        }
        return primero / segundo;
    }

    /**
     * Eleva una base a un exponente.
     *
     * @param base número que se eleva
     * @param exponente potencia a la que se eleva la base
     * @return resultado de elevar la base al exponente
     */
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    /**
     * Calcula la raíz cuadrada del valor absoluto de un número.
     *
     * @param numero número cuya raíz cuadrada se calcula
     * @return raíz cuadrada del valor absoluto del número
     */
    public static double raizCuadrada(double numero) {
        return Math.sqrt(Math.abs(numero));
    }

    /**
     * Calcula el seno de un ángulo expresado en grados.
     *
     * @param grados ángulo en grados
     * @return seno del ángulo
     */
    public static double seno(double grados) {
        return Math.sin(Math.toRadians(grados));
    }

    /**
     * Calcula el coseno de un ángulo expresado en grados.
     *
     * @param grados ángulo en grados
     * @return coseno del ángulo
     */
    public static double coseno(double grados) {
        return Math.cos(Math.toRadians(grados));
    }

    /**
     * Convierte una temperatura de grados Celsius a Fahrenheit.
     *
     * @param celsius temperatura en grados Celsius
     * @return temperatura equivalente en grados Fahrenheit
     */
    public static double celsiusAFahrenheit(double celsius) {
        return celsius * 1.8 + 32;
    }

    /**
     * Convierte una temperatura de grados Fahrenheit a Celsius.
     *
     * @param fahrenheit temperatura en grados Fahrenheit
     * @return temperatura equivalente en grados Celsius
     */
    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    /**
     * Convierte una distancia de kilómetros a millas.
     *
     * @param kilometros distancia en kilómetros
     * @return distancia equivalente en millas
     */
    public static double kilometrosAMillas(double kilometros) {
        return kilometros / 1.60934;
    }

    /**
     * Convierte una distancia de millas a kilómetros.
     *
     * @param millas distancia en millas
     * @return distancia equivalente en kilómetros
     */
    public static double millasAKilometros(double millas) {
        return millas * 1.60934;
    }

    /**
     * Convierte un peso de kilogramos a libras.
     *
     * @param kilogramos peso en kilogramos
     * @return peso equivalente en libras
     */
    public static double kilogramosALibras(double kilogramos) {
        return kilogramos * 2.20462;
    }

    /**
     * Convierte un peso de libras a kilogramos.
     *
     * @param libras peso en libras
     * @return peso equivalente en kilogramos
     */
    public static double librasAKilogramos(double libras) {
        return libras / 2.20462;
    }
}