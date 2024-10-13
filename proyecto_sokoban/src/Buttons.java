/**
 * La clase Buttons almacena la posición de los botones del mapa y permite 
 * verificar si una posición del mapa determinada es la posición de un botón.
 *
 * @author Josías Orozco Rivera
 * @version 1.0 
 */
public class Buttons {
  /**
   * Array de enteros para almacenar las posiciones de los botones.
   */
  public int[][] positions = new int[50][50];

  /**
   * Contador de botones dentro del mapa.
   */
  private int counter = 0;

  /**
   * Constructor por defecto de la clase Buttons.
   */
  public Buttons() {
  }

  /**
   * El método setButtons recibe las posiciones de un botón en el mapa y 
   * la agrega al array positions.
   *
   * @param row Recibe la posición de un botón en su Y axis (fila).
   * @param column Recibe la posición de un botón en su X axis (columna).
   */
  public void setButtons(int row, int column) {
    this.positions[this.counter][0] = row; 
    this.positions[this.counter][1] = column; 
    this.counter += 1;
  }

  /**
   * El método isButton recibe una posición en (x,y) y determina si 
   * dicha posición es un botón en el mapa.
   *
   * @param row Recibe una coordenada en su Y axis (fila).
   * @param column Recibe una coordenada en su X axis (columna).
   * 
   * @return Devuelve verdadero si la coordenada es de un botón,
   de lo contrario, devuelve falso.
   */
  public boolean isButton(int row, int column) {
    for (int i = 0; i < this.counter; i++) {
      int buttonY = positions[i][0];
      int buttonX = positions[i][1];

      if (buttonY == row && buttonX == column) {
        return true;
      }
    }

    return false;
  }

  /**
   * El método getButtonCounter devuelve la cantidad de botones presentes
   en el mapa.
   *
   * @return Devuelve el contador de botones.
   */
  public int getButtonCounter() {
    return this.counter;
  }
}