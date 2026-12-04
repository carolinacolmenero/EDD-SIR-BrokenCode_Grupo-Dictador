# Calculadora Super Total

Calculadora por consola en Java, desarrollada como proyecto conjunto de **Entornos de Desarrollo (EDD)** y **Sistemas Informáticos (SIR)** del primer trimestre.

Partimos de un código con errores (*BrokenCode*). Lo hemos corregido, refactorizado en funciones pequeñas y cubierto con pruebas unitarias hasta alcanzar el **100 % de cobertura**, frente al 60 % que se pedía.

## Funcionalidades

| Nº | Operación | Qué pide | Función |
|----|-----------|----------|---------|
| 1 | Sumar | Dos números | `sumar` |
| 2 | Restar | Dos números | `restar` |
| 3 | Multiplicar | Dos números | `multiplicar` |
| 4 | Dividir | Dos números | `dividir` |
| 5 | Potencia | Base y exponente | `potencia` |
| 6 | Raíz cuadrada | Un número | `raizCuadrada` |
| 7 | Seno | Ángulo en grados | `seno` |
| 8 | Coseno | Ángulo en grados | `coseno` |
| 9 | Celsius a Fahrenheit | Temperatura | `celsiusAFahrenheit` |
| 10 | Fahrenheit a Celsius | Temperatura | `fahrenheitACelsius` |
| 11 | Kilómetros a millas | Distancia | `kilometrosAMillas` |
| 12 | Millas a kilómetros | Distancia | `millasAKilometros` |
| 13 | Kilogramos a libras | Peso | `kilogramosALibras` |
| 14 | Libras a kilogramos | Peso | `librasAKilogramos` |
| 15 | Salir | — | — |

### Comportamientos especiales

- **División entre cero:** devuelve `0` en lugar de `Infinity`.
- **Raíz de un número negativo:** se calcula sobre su valor absoluto (`√-9 = 3`).
- **Texto en lugar de un número:** muestra un aviso y vuelve al menú, sin cerrar el programa.
- **Opción inexistente:** muestra `Opcion no valida. Prueba otra vez.`

## Requisitos

- Java 17 o superior
- Maven 3

## Cómo usarlo

Ejecutar las pruebas:

```bash
mvn test
```

Generar el `.jar` y lanzar la calculadora:

```bash
mvn package
java -jar target/calculadora-terminal-1.0-SNAPSHOT.jar
```

Ejemplo de uso:

```
======================================
       CALCULADORA SUPER TOTAL
======================================
1. Sumar
...
15. Salir
Elige una opcion: 7
Escribe el valor: 90
El seno de 90.0 grados es 1.0
```

## Estructura del proyecto

```
src/
├── main/java/es/daw/calculadora/
│   └── Calculadora.java        # Código de la calculadora
└── test/java/es/daw/calculadora/
    └── CalculadoraTest.java    # Pruebas unitarias (JUnit 5)
documentacion.md                # Preparación del entorno (máquina virtual, copias de seguridad, Java)
imgs/                           # Capturas usadas en la documentación
pom.xml                         # Configuración de Maven
```

## Organización del código

`Calculadora.java` está dividido en tres niveles, de forma que cada parte se puede probar por separado:

| Nivel | Funciones | Responsabilidad |
|-------|-----------|-----------------|
| Interfaz | `main`, `mostrarMenu`, `leerNumero` | Bucle del menú, lectura por teclado y control de errores de entrada |
| Coordinación | `operarConDosNumeros`, `operarConUnNumero`, `calcular`, `mensajeResultado` | Pedir los datos, elegir la operación según la opción y construir el mensaje del resultado |
| Operaciones | `sumar`, `restar`, `multiplicar`, `dividir`, `potencia`, `raizCuadrada`, `seno`, `coseno` y las 6 conversiones | Una función pura por operación, sin entrada ni salida por consola |

Las opciones del menú están definidas como constantes (`OPCION_SUMAR`, `OPCION_SALIR`…) para evitar números mágicos.

## Errores corregidos

| Operación | Error original | Corrección |
|-----------|----------------|------------|
| Seno | Se calculaba en radianes aunque el menú indica grados | `Math.sin(Math.toRadians(grados))` |
| Coseno | Usaba `3.14` en lugar de π | `Math.cos(Math.toRadians(grados))` |
| Fahrenheit a Celsius | Faltaban paréntesis: `F - 32 / 1.8` | `(F - 32) / 1.8` |
| Kilogramos ↔ libras | Factor impreciso `2.2` | `2.20462` |
| Entrada de datos | El programa se cerraba al escribir texto | `try/catch` de `InputMismatchException` |

## Pruebas y cobertura

Las pruebas están hechas con **JUnit 5** y alcanzan el **100 % de cobertura** de `Calculadora.java`.

| Test | Qué comprueba |
|------|---------------|
| `crearCalculadora` | Que la clase se puede instanciar |
| `operacionesBasicas` | Suma, resta, multiplicación y división, incluida la división entre cero |
| `potenciaYRaizCuadrada` | Potencia y raíz, incluido un número negativo |
| `senoYCosenoEnGrados` | Seno y coseno con ángulos en grados |
| `conversionesDeTemperatura` | Celsius ↔ Fahrenheit |
| `conversionesDeDistanciaYPeso` | Kilómetros ↔ millas y kilogramos ↔ libras |
| `opcionInvalidaDevuelveCero` | Que una opción inexistente devuelve `0` |
| `mensajesDeResultado` | El texto de cada mensaje de resultado |
| `operacionesPorConsola` | `operarConDosNumeros` y `operarConUnNumero` usando un `Scanner` sobre un texto |
| `menuManejaErroresYPermiteSalir` | El programa completo (`main`): simula la entrada por teclado con `System.setIn`, captura la salida con `System.setOut` y comprueba el aviso de error, la opción no válida, dos operaciones y la salida |

Gracias a este último test también queda cubierto `main`, que es la parte que normalmente no se puede probar en una aplicación de consola.

## Flujo de trabajo con Git

| Rama | Uso |
|------|-----|
| `main` | Rama principal |
| `develop` | Cambios en el código de la calculadora |
| `features` | Pruebas unitarias |

- Los cambios de código se hacen en `develop` y se llevan a `features` con un merge para escribir sus pruebas.
- Una vez listas, las pruebas se integran de vuelta en `develop`.
- Los commits de pruebas siguen el formato *Conventional Commits* (`test(suma): …`, `refactor: …`) y cierran sus *issues* con `Closes #N`.

## Documentación

La preparación del entorno de desarrollo (máquina virtual, gestión del sistema, copias de seguridad e instalación de Java) está en [documentacion.md](documentacion.md).