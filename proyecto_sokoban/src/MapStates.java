/**
 * La clase MapStates permite almacenar y devolver movimientos anteriores (matrices) del
 * jugador.
 *
 *@author Josías Orozco Rivera
 *@version 1.0
 */
public class MapStates {
  /**
   * La variable states es un arreglo tridimensional que permite almacenar los
   * movimientos (matrices) del jugador.
   */
  private char[][][] states = new char[10][][];

  /**
   * La variable counter permite determinar cuántos movimientos previos se han
   * almacenado.
   */
  private int counter = 0;

  /**
   * Constructor por defecto de la clase MapStates.
   */
  public MapStates() {

  }

  /**
   * El metodo getStates permite obtener el movimiento (matriz) más reciente.
   *
   * @return Devuelve la matriz más reciente.
   */
  public char[][] getStates() {
    if (this.counter == 0) {
      return null;
    }

    char[][] recentState = this.states[this.counter - 1];
    this.counter--;

    return recentState;
  }

  /**
   * El metodo setStates permite almacenar un movimiento (matriz) del jugador.
   *
   * @param matriz Recibe una matriz de tipo char.
   */
  public void setStates(char[][] matriz) {
    if (this.counter < this.states.length) {

      this.states[this.counter] = matriz;
      this.counter++;
    } else {

      for (int i = 1; i < this.states.length; i++) {
        this.states[i - 1] = this.states[i];
      }

      this.states[this.counter - 1] = matriz;

    }
  }

  /**
   * El metodo getCounter permite obtener la cantidad de movimientos almacenados.
   *
   * @return Devuelve el contador de movimientos almacenados.
   */
  public int getCounter() {
    return this.counter;
  }

}
