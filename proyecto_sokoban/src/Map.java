import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Clase Map es un objeto cuya instancia almacena y modificar un
 * nivel del juego, así como operar algunas de sus funciones.
 *
 * @author Josías Orozco Rivera
 * @version 1.0
 *
 */
public class Map {
  /**
   * input es una variable de tipo Scanner que permite leer datos de la entrada
   * estándar.
   */
  private Scanner input;

  /**
   * buttons es una variable de tipo Buttons que me permite almacenar y manejar
   * sus usos dentro del juego Sokoban.
   */
  private Buttons buttons = new Buttons();

  /**
   * board es un Array que permite almacenar el mapa del juego como una matriz.
   */
  private char[][] board;

  /**
   * rows es una variable de tipo int que permite almacenar la cantidad de filas
   * de la matriz.
   */
  private int rows;

  /**
   * columns es una variable de tipo int que permite almacenar
   * la cantidad de columnas de la matriz.
   */
  private int columns;

  /**
   * posX es una variable de tipo int que permite almacenar la posicion
   * en el X axis del personaje (columnas).
   */
  private int posX;

  /**
   * posY es una variable de tipo int que permite almacenar la posicion
   * en el Y axis del personaje (filas).
   */
  private int posY;

  /**
   * Constructor de la clase. Crea un mapa del juego a partir de la
   * lectura de un txt.
   * Carga el nivel, obtiene la posicion inicial del jugador y envía los
   * botones del mapa a un objeto de tipo Buttons.
   *
   * @param path Recibe una dirección de un archivo txt desde el cual se
   * carga el nivel.
   */
  public Map(final String path) { // Constructor de la clase.
    loadLevel(path);
    playerPosition();
    sendButtons();
  }

  /**
   * El método loadLevel carga un archivo txt desde una dirección y
   * lo transforma en una matriz.
   *
   * @param path Recibe una dirección de un archivo txt desde el cual
   * se carga el nivel.
   */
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

  /**
   * El método getRows permite obtener la cantidad de filas del mapa (matriz).
   *
   * @return Devuelve la cantidad de filas del mapa(matriz).
   */
  public int getRows() {
    return this.rows;
  }

  /**
   * El método getRows permite obtener la cantidad de
   * columnas del mapa (matriz).
   *
   * @return Devuelve la cantidad de columnas del mapa (matriz).
   */
  public int getColumns() {
    return this.columns;
  }

  /**
   * El método getMatrix permite obtener la matriz del mapa.
   *
   * @return Devuelve la matriz de tipo char.
   */
  public char[][] getMatrix() {
    return this.board;
  }

  /**
   * El método getPosX permite obtener la posición en el X axis (columnas)
   * del jugador.
   *
   * @return Devuelve la coordenada en el X axis (columnas) del jugador.
   */
  public int getPosX() {
    return this.posX;
  }

  /**
   * El método getPosY permite obtener la posición en el
   * Y axis (filas) del jugador.
   *
   * @return Devuelve la coordenada en el Y axis (filas) del jugador.
   */

  public int getPosY() {
    return this.posY;
  }

  /**
   * El método sendButtons permite obtener las coordenadas de los botones del
   * mapa para, posteriormente, enviarlas al objeto tipo Buttons.
   */
  private void sendButtons() {
    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < this.columns; j++) {
        if (this.board[i][j] == '•') {
          buttons.setButtons(i, j);

        }
      }
    }
  }

  /**
   * El método getButtonPositions crea una matriz con las coordenadas
   * de los botones  en el mapa.
   *
   * @return Duelve una matriz con las coordenadas de los botones.
   */
  public int[][] getButtonPositions() {
    int[][] buttonPositions = new int[50][50];

    for (int i = 0; i < buttons.getButtonCounter(); i++) {
      buttonPositions[i][0] = buttons.getPositions(i, 0);
      buttonPositions[i][1] = buttons.getPositions(i, 1);
    }

    return buttonPositions;
  }

  /**
   * El método teleportMove se encarga de teletransportar al personaje a una
   * coordenada del mapa (matriz).
   *
   * @param row Recibe la coordenada en el Y axis (filas).
   * @param column Recibe la coordenada en el X axis (columnas).
   */
  public void teleportMove(final int row, final int column) {
    char aux = ' ';
    this.board[row][column] = this.board[posY][posX];
    if (buttons.isButton(posY, posX)) {
      this.board[posY][posX] = '•';
    } else {
      this.board[posY][posX] = aux;
    }
    this.posX = column;
    this.posY = row;
  }

  /**
   * El método playerPosition ubica la posicion del personaje en el mapa.
   */
  private void playerPosition() { // Obtiene las coordenadas del jugador
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        if (board[i][j] == '☻') {
          this.posY = i;
          this.posX = j;
        }
      }
    }
  }


  /**
   * El método replaceMap cambia la matriz actual por una brindada.
   *
   * @param matriz Recibe una matriz de tipo char.
   */
  public void replaceMap(final char[][] matriz) {
    if (matriz == null) {
      return;
    }
    this.board = matriz;
    playerPosition();

  }

  /**
   * El método getButtonAmount permite obtener la
   * cantidad de botones en el mapa (matriz).
   *
   * @return Devuelve la cantidad de botones en el mapa (matriz).
   */
  public int getButtonAmount() {
    int b = buttons.getButtonCounter();
    return b;
  }


  /**
   * El metodo playerMovement controla el movimiento
   * del jugador una vez que el movimiento deseado sea verificado por la clase
   * Game. Se encarga de mover al jugador a lo largo de la matriz, asi
   * como su capacidad de empujar cajas.
   *
   * @param movement Recibe la tecla (w,a,s,d) del usuario.
   * @param hayCaja REcibe true o false para indicar si el movimiento involucra
   empujar una caja o no.
   */
  public void playerMovement(char movement, boolean hayCaja) {
    char aux;
    char caja;

    // Movimiento si hay una caja adyacente al jugador.
    if (hayCaja) {
      switch (movement) {
        case 'W':

          caja = ' ';
          this.board[this.posY - 2][this.posX]
          = this.board[this.posY - 1][this.posX];

          this.board[this.posY - 1][this.posX] = caja;

          aux = ' ';
          this.board[this.posY - 1][this.posX]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY -= 1;
          break;

        case 'A':

          caja = ' ';
          this.board[this.posY][this.posX - 2]
          = this.board[this.posY][this.posX - 1];

          this.board[this.posY][this.posX - 1] = caja;

          aux = ' ';
          this.board[this.posY][this.posX - 1]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX -= 1;
          break;

        case 'S':

          caja = ' ';
          this.board[this.posY + 2][this.posX]
          = this.board[this.posY + 1][this.posX];

          this.board[this.posY + 1][this.posX] = caja;

          aux = ' ';
          this.board[this.posY + 1][this.posX]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY += 1;
          break;

        case 'D':

          caja = ' ';
          this.board[this.posY][this.posX + 2]
          = this.board[this.posY][this.posX + 1];

          this.board[this.posY][this.posX + 1] = caja;

          aux = ' ';
          this.board[this.posY][this.posX + 1]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX += 1;
          break;

        default:
          break;

      }

      // Movimiento si no hay una caja
    } else if (!hayCaja) {
      switch (movement) {
        case 'W':
          aux = ' ';
          this.board[this.posY - 1][this.posX]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY -= 1;
          break;

        case 'A':
          aux = ' ';
          this.board[this.posY][this.posX - 1]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX -= 1;
          break;

        case 'S':
          aux = ' ';
          this.board[this.posY + 1][this.posX]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posY += 1;
          break;

        case 'D':
          aux = ' ';
          this.board[this.posY][this.posX + 1]
          = this.board[this.posY][this.posX];

          if (buttons.isButton(this.posY, this.posX)) {
            this.board[this.posY][this.posX] = '•';

          } else {
            this.board[this.posY][this.posX] = aux;

          }

          this.posX += 1;
          break;

        default:
          break;

      }
    }
  }
}
