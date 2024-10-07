/**
 * 
 * Clase Main ejecuta el programa y sus clases.
 * @author Josías Orozco
 * @version 1.0
 * 
 */
public class Main {
  /**
   * 
   * Método main inicia la ejecución del programa.
   * 
   * @param args Argumentos del programa.
   */
  public static void main(final String[] args){
    //Menu menu = new Menu();
    //menu.start();
    //menu.run();
    //menu.close();
    Game game = new Game();
    PowerUp p = new PowerUp();
    game.startGame();
    p.printPowerUpScreen(game.mapMatrix);
  
  }
}