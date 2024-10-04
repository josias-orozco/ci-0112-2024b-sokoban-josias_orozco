import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * 
 * Clase Map es un objeto cuya instancia almacena y es capaz de modificar un
 * nivel del juego.
 * 
 * @author Josías Orozco
 * @version 1.0
 * 
 */
public class Map {

  private Scanner input;
  private Buttons buttons = new Buttons();
  private char[][] board;
  private int rows;
  private int columns;
  private int posX;
  private int posY;

  // Constructor de la clase.
  public Map(final String path) {
    loadLevel(path);
    playerPosition();
    sendButtons();
  }

  // Metodo para cargar el mapa.
  private void loadLevel(final String path) {
    File file = new File(path);
    try {

      this.input = new Scanner(file);

      this.rows = input.nextInt();
      this.columns = input.nextInt();

      board = new char[this.rows][this.columns];
      input.nextLine();

      for (int i = 0; i < this.rows; i++) {
        String aux = input.nextLine();

        for (int j = 0; j < this.columns; j++) {
          board[i][j] = aux.charAt(j);
        }
      }

    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }
  }

  //Obtiene la cantidad de filas (ancho del mapa).
  public int getRows() {
    return this.rows;
  }

  // Obtiene la cantidad de columnas (largo del mapa).
  public int getColumns() {
    return this.columns;
  }

  // Obtiene la matriz del mapa.
  public char[][] getMatrix() {
    return this.board;
  }

  // Obtiene la posición en el eje X del jugador.
  public int getPosX() {
    return this.posX;
  }

  // Obtiene la posición en el eje Y del jugador.
  public int getPosY() {
    return this.posY;
  }

  // Envía los botones del mapa a la clase Buttons.
  private void sendButtons() {
    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < this.columns; j++) {
        if (this.board[i][j] == '•') {
          buttons.getButtons(i, j); // Las coordenadas se pasaan e terminos de filas y columnas. Sin embargo, en las
                                    // otras clases, se reciben en su posicion relativa en dos dimensiones.
        } 

      }
    }

  }

  // Crea una matriz que posee la posición de los botones.
  public int[][] getButtonPositions(){  
    int[][] buttonPositions = new int[50][50];

    for (int i=0; i<buttons.getButtonCounter(); i++){
      buttonPositions[i][0] = buttons.positions[i][0];
      buttonPositions[i][1] = buttons.positions[i][1];
    }
    
    return buttonPositions;
  }

  // Obtiene las coordenadas del jugador
  public void playerPosition() {
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        if (board[i][j] == '☻') {
          this.posY = i;
          this.posX = j;
        }
      }
    }
  }

  // Cambia el mapa a una matriz brindada.
  public void replaceMap(char[][] matriz){
    if(matriz == null){
      return;
    }
    this.board = matriz;
    playerPosition();

  }

  // Obtiene la cantidad de botones en el mapa actual.
  public int getButtonAmount() {
    int b = buttons.getButtonCounter();
    return b;
  }

  // Metodo que se encarga del movimiento del jugador 
  // (unicamente cuando la validez del movimiento fue verificada en Game)
  public void playerMovement(char movement, boolean hayCaja) {
    char aux;
    char caja;

    // Movimiento si hay una caja adyacente al jugador.
    if (hayCaja) {
      switch (movement) {
        case 'W':

          caja = ' ';
          this.board[this.posY - 2][this.posX] = this.board[this.posY - 1][this.posX];
          this.board[this.posY - 1][this.posX] = caja;

          aux = ' ';
          this.board[this.posY - 1][this.posX] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY -= 1;
          break;

        case 'A':

          caja = ' ';
          this.board[this.posY][this.posX - 2] = this.board[this.posY][this.posX - 1];
          this.board[this.posY][this.posX - 1] = caja;

          aux = ' ';
          this.board[this.posY][this.posX - 1] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX -= 1;
          break;

        case 'S':

          caja = ' ';
          this.board[this.posY + 2][this.posX] = this.board[this.posY + 1][this.posX];
          this.board[this.posY + 1][this.posX] = caja;

          aux = ' ';
          this.board[this.posY + 1][this.posX] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY += 1;
          break;

        case 'D':

          caja = ' ';
          this.board[this.posY][this.posX + 2] = this.board[this.posY][this.posX + 1];
          this.board[this.posY][this.posX + 1] = caja;

          aux = ' ';
          this.board[this.posY][this.posX + 1] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX += 1;
          break;

      }
    }

    // Movimiento si no hay una caja
    else if (!hayCaja) {
      switch (movement) {
        case 'W':
          aux = ' ';
          this.board[this.posY - 1][this.posX] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY -= 1;
          break;

        case 'A':
          aux = ' ';
          this.board[this.posY][this.posX - 1] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX -= 1;
          break;

        case 'S':
          aux = ' ';
          this.board[this.posY + 1][this.posX] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY += 1;
          break;

        case 'D':
          aux = ' ';
          this.board[this.posY][this.posX + 1] = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX += 1;
          break;

      }
    }
  }

}