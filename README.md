## Eduardo Ramon
Ejercicio 01: Validación de Signos

Explicación del ejercicio
En este ejercicio se debe comprobar si una cadena de símbolos está bien escrita. Esto significa que cada símbolo que se abre debe cerrarse correctamente y en el orden adecuado.

Descripción de la solución
Se usa un stack para guardar los símbolos de apertura. Cuando aparece un símbolo de cierre, se verifica que coincida con el último símbolo abierto. Si no coincide o falta un símbolo, la cadena es incorrecta. Al final, si no queda ningún símbolo pendiente, la cadena es válida.

![alt text](image-1.png)

Ejercicio 02: Ordenar un Stack

Explicación del ejercicio
El objetivo es ordenar los elementos de un stack para que el número más pequeño quede arriba, usando solo stacks y sin convertir los datos a otras estructuras.

Descripción de la solución
Se utiliza un stack adicional como apoyo. Los elementos se van sacando del stack original y se colocan en el stack auxiliar en el orden correcto. Al terminar, los elementos se devuelven al stack original, quedando ordenado correctamente.

![alt text](image-2.png)

Ejercicio 03: Palíndromo usando Colas

Explicación del ejercicio
Este ejercicio busca verificar si una palabra se lee igual de izquierda a derecha que de derecha a izquierda, utilizando colas en lugar de comparar directamente la palabra.

Descripción de la solución
Primero se guardan los caracteres de la palabra en una cola. Luego se crea otra cola con los caracteres en orden inverso usando una cola auxiliar. Finalmente, se comparan ambas colas. Si todos los caracteres coinciden, la palabra es un palíndromo.

![alt text](image-3.png)