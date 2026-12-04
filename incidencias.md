# Incidencias que encontramos

Durante el trabajo surgieron algunos problemas. Aquí contamos qué pasó y cómo los resolvimos.

## 1. La primera copia de seguridad se quedaba corta

Al principio copiamos una carpeta concreta con `cp -r ~/Documentos/Proyecto ~/CopiasSeguridad/` y comprobamos que podíamos recuperar `prueba.txt`. Esa prueba sirvió para confirmar que la copia funcionaba, pero vimos que no era suficiente: solo guardaba esa carpeta y no protegía el resto del entorno, como las herramientas instaladas y la configuración del sistema.

Para cubrir mejor los datos, clonamos la máquina virtual en VirtualBox y también preparamos copias comprimidas `.tar.gz` de los archivos de trabajo. Estas copias se automatizaron con `tar` y `cron`.

![Primera prueba de copia manual con cp -r](imgs/copiaManualInicial.png)
![Comprobación de restauración en la prueba inicial con cp](imgs/restauracionManualInicial.png)

## 2. Un error al escribir `backup.sh`

Cuando escribimos el script por primera vez, pusimos asteriscos (`*`) donde debían ir guiones y espacios. Por eso `tar` daba un error y no creaba el archivo comprimido.

Revisamos el script con `nano`, corregimos las opciones y las rutas (`-czf`, `/home/$USER/backup_home.tar.gz` y `/home/$USER/Documentos`) y añadimos un mensaje para confirmar que la copia se había realizado.

![Incidencia de sintaxis en el script backup.sh](imgs/scriptBackupErrorSintaxis.png)
![Script backup.sh corregido con tar](imgs/scriptBackupCorregido.png)

## 3. La conversión de Fahrenheit a Celsius daba un resultado incorrecto

Al probar la conversión, vimos que 212 °F no se convertía correctamente a 100 °C. El problema era que la fórmula dividía entre 1,8 antes de restar 32.

Lo solucionamos agrupando la resta con paréntesis: `(fahrenheit - 32) / 1.8`. Después comprobamos la conversión con una prueba.

## 4. La primera vez no alcanzamos la cobertura mínima

Al medir la cobertura por primera vez, las pruebas no llegaban al 60 % que se pedía. Revisamos qué partes del programa todavía no se estaban probando y añadimos casos para cubrirlas. Luego repetimos la medición y alcanzamos el objetivo que se recoge en la documentación final.
