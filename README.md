# Calculadora Super Total

Calculadora interactiva de consola desarrollada en Java como proyecto de **Entornos de Desarrollo (EDD)** y **Sistemas Informáticos (SIR)**. Partimos de un código con errores, lo corregimos y organizamos sus operaciones para que puedan probarse individualmente.

## Funcionalidades

El menú permite elegir entre estas operaciones:

| Opción | Operación | Datos solicitados |
|---:|---|---|
| 1 | Sumar | Dos números |
| 2 | Restar | Dos números |
| 3 | Multiplicar | Dos números |
| 4 | Dividir | Dos números |
| 5 | Potencia | Base y exponente |
| 6 | Raíz cuadrada | Un número |
| 7 | Seno | Ángulo en grados |
| 8 | Coseno | Ángulo en grados |
| 9–10 | Conversión Celsius ↔ Fahrenheit | Una temperatura |
| 11–12 | Conversión kilómetros ↔ millas | Una distancia |
| 13–14 | Conversión kilogramos ↔ libras | Un peso |
| 15 | Salir | — |

### Comportamientos especiales

- La división entre cero devuelve `0`.
- Para la raíz cuadrada se usa el valor absoluto; por ejemplo, la raíz de `-9` es `3`.
- Si se escribe texto en vez de un número al elegir una opción, se muestra un error y vuelve a aparecer el menú.
- Una opción inexistente muestra un aviso y permite seguir usando la calculadora.

## Requisitos

- Java 17 o superior
- Maven 3 o superior

## Ejecutar y probar

Desde la carpeta del proyecto:

```bash
# Ejecutar las pruebas unitarias
mvn test

# Crear el JAR
mvn package

# Iniciar la calculadora
java -jar target/calculadora-terminal-1.0-SNAPSHOT.jar
```


## Pruebas

Las pruebas usan JUnit 5. Actualmente hay ocho métodos de prueba que comprueban la creación de la calculadora, las operaciones, las conversiones, las opciones no válidas y los mensajes de resultado. Para ejecutarlas se usa `mvn test`.



## JavaDoc

La clase y sus métodos públicos incluyen comentarios JavaDoc. Para generar la documentación HTML localmente:

```bash
mvn javadoc:javadoc
```

Los archivos se generan en `target/site/apidocs/`, una carpeta ignorada por Git. Además, el flujo de GitHub Actions de [javadoc.yml](.github/workflows/javadoc.yml) vuelve a generarlos cuando se actualiza `main` y los adjunta a esa ejecución como artefacto descargable durante 30 días.

## Estructura del proyecto

```text
src/
├── main/java/es/daw/calculadora/
│   └── Calculadora.java          # Menú y operaciones
└── test/java/es/daw/calculadora/
    └── CalculadoraTest.java      # Pruebas unitarias con JUnit 5

.github/workflows/
└── javadoc.yml                   # Generación de JavaDoc al actualizar main

documentacion.md                  # Preparación del entorno y desarrollo
incidencias.md                    # Problemas encontrados y cómo se resolvieron
pom.xml                           # Dependencias y configuración de Maven
```

## Incidencias y documentación del trabajo

En [documentacion.md](documentacion.md) se explica la preparación del entorno y el proceso seguido para analizar, corregir y probar el programa. El archivo [incidencias.md](incidencias.md) reúne los problemas detectados, incluido el primer intento de copia de seguridad, un error en `backup.sh`, la conversión de Fahrenheit a Celsius y la primera medición de cobertura por debajo del mínimo exigido.
