# Proyecto programado #1: Juego Sokoban en la terminal

## Introducción

**Sokoban** es un juego de rompecabazas (*puzzle*) que se originó en Japón, creado por **Hiroyuki Imabayashi**. El juego fue diseñado en 1981 y se publicó en diciembre de 1982. El nombre Sokoban significa "encargado del almacén" en japonés, y refleja la temática del juego, donde el jugador debe mover cajas dentro de un almacén para colocarlas en ubicaciones específicas. Aunque la premisa es sencilla, el juego es famoso por su complejidad estratégica, ya que requiere planificación y paciencia para completar los niveles sin quedar atrapado o bloquear las cajas en posiciones irreversibles.

## Objetivo del Proyecto

En este proyecto, se le solicita a cada grupo crear una versión del juego Sokoban que se juegue desde la terminal. El jugador controlará un personaje que deberá empujar las cajas para llevarlas a sus posiciones objetivo dentro de un mapa delimitado. El juego debe incluir un menú principal y al menos 3 niveles diferentes, cada uno con una mayor complejidad en la disposición del mapa y las cajas. Los niveles deberán cargarse/leerse de un archivo de texto `.txt`. Cada grupo deberá crear su propio sistema de codificación para guardar el nivel en un archivo de texto utilizando caracteres `ascii`.

Además de las típicas mécanicas de juego de Sokoban, cada grupo deberá incluir un *power up* (poder extraordinario) que le permitirá a los jugadores resolver niveles que no se podrían resolver sin el *power up*. Un ejemplo de *power up* sería poder agarrar un mazo que permite romper paredes. Otro ejemplo sería la inclusión de puertas que pueden ser abiertas utilizando llaves que el jugador debe recolectar en el ma
an.

## Instrucciones de compilado y ejecución

1. **Compilar el proyecto**
   - Navegue al directorio en donde se encuentran los archivos **.java**, por ejemplo:
     `cd src`
   - Compile los archivos **.java** presentes en el directiorio con el comando: `javac *.java`

2. **Ejecutar el programa**
   - Una vez que la compilación sea exitosa, puede ejecutar el juego con el siguiente comando: `java Main`

3. **Una vez iniciado el programa**
   - Al iniciar el programa, se le mostrará el siguiente menú:

    ```Bienvenido al juego Sokoban
       1. Empezar el videojuego   
       2. Controles
       3. Créditos
       4. Salir
    ```

    - Usted deberá elegir alguna de las opciones del menú, ingresando su número respectivo en la entrada de la consola.
      Se le recomienda leer los controles antes de iniciar. En caso de no ingresar un número válido, el programa continuará esperando por una entrada válida.

## Créditos

- **Nombre:** Josías Orozco Rivera
- **Carnet:** C4I127
- **Contacto:** [josias.orozco at ucr.ac.cr](josias.orozco@ucr.ac.cr)
- II-2024
