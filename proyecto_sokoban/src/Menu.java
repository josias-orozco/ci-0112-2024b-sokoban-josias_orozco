import java.util.Scanner;
/**
 * La clase Menu permite la interacción del usuario con el juego Sokoban.
 *
 * @author Josías Orozco Rivera
 * @version 1.0
 */

public class Menu {
  /**
   * Variable de tipo Scanner para recibir datos de la entrada estándar.
   */
  private Scanner input;

  /**
   * Variable de tipo Game que contiene al juego Sokoban. 
   */
  private Game sokoban;
  
  /**
   * Método start inicia la variable tipo Scanner y la variable tipo Game.
   */
  public void start() {
    this.input = new Scanner(System.in);
    this.sokoban = new Game();
  }

  /**
   * Método run inicia la ejecución del Menu.
   */
  public void run() {
    int choice = 0;
    while (true) {
      sokoban.cleanConsole();
      System.out.println("""
                   Bienvenido al juego Sokoban
                   1. Empezar el videojuego
                   2. Controles
                   3. Créditos
                   4. Salir
                   """);

      choice = input.nextInt();
      switch (choice) {
        case 1:
          sokoban.startGame();
          break;

        case 2:
          sokoban.cleanConsole();
          
          System.out.println("""
              
              -El movimiento se controla con las teclas W,A,S,D. 
               Debe colocarlas en la entrada y presionar ENTER para registar un
               movimiento.

              -Puede reiniciar el nivel en cualquier momento colocando una 'X' 
               en la entrada y presionando ENTER.

              -Puede regresar hasta 10 movimientos previos colocando una 'R' en
               la entrada y presionando ENTER.

              -Puede salir del juego y regresar al menú principal colocando una
               'F' en la entrada y presionando ENTER.
              
              -Puede utilizar el poder, una vez recogido en el mapa (ícono ♥), colocando 
               una 'P' en la entrada y presionando ENTER.
               
              Presione ENTER para regresar al menú principal
              """);
          this.input.nextLine();
          input.nextLine(); 
            
          break;
        
        case 3:
          sokoban.cleanConsole();
          System.out.println("""
              Autor: Josías Orozco Rivera C4I127
              Correo: josias.orozco@ucr.ac.cr
              
              Presione ENTER para regresar al menú principal
              """);
          this.input.nextLine();
          input.nextLine();
          break;

        case 4:
        
          return;
          
        default:
          continue;

      }
    }

    
  }

  /**
   * El método close cierra la variable de tipo Scanner.
   */
  public void close() {
    this.input.close();
  }

}
