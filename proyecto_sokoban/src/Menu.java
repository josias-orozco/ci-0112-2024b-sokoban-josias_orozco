import java.util.Scanner;
public class Menu {
  private Scanner input;
  private Game sokoban;
  public void start(){
    this.input = new Scanner(System.in);
    this.sokoban = new Game();
  }

  public void run(){
    int choice = 0;
    while(true){
      sokoban.cleanConsole();
      System.out.println("""
                   Bienvenido al juego Sokoban
                   1. Empezar el videojuego
                   2. Controles
                   3. Créditos
                   4. Salir
                   """);

      choice = input.nextInt();
      switch(choice){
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
              
              Presione ENTER para regresar al menú principal
              """);
          this.input.nextLine();
          String skip = input.nextLine();
            
          break;
        
        case 3:
          sokoban.cleanConsole();
          System.out.println("""
              Autor: Josías Orozco Rivera C4I127
              Correo: josias.orozco@ucr.ac.cr
              
              Presione ENTER para regresar al menú principal
              """);
          this.input.nextLine();
          skip = input.nextLine();
          break;

        case 4:
        
          return;

      }
    }

    
  }


  public void close(){
    this.input.close();
  }

}
