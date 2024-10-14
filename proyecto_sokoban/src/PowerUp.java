/**
 * La clase PowerUp permite utilizar y operar el powerup dentro del juego Sokoban.
 *
 * @author Josías Orozco Rivera
 * @version 1.0
 */
public class PowerUp {

  /**
   * Constructor por defecto de la clase PowerUp.
   */
  public PowerUp() { 
  }

  /**
   * numeritos es un array de caracteres que almacena números subíndice para ser
   * utilizados en el mapa del powerup.
   */
  private char[] numeritos = { '₀', '₁', '₂', '₃', '₄', '₅', '₆', '₇', '₈', '₉' };

  /**
   * El método transformNumber permite transformar números normales en subíndice
   * y colocarlos en el mapa para representar coordenadas.
   *
   * @param numero Recibe un número normal.
   * @return Devuelve un número subíndice.
   */
  private String transformNumber(int numero) {  // Transforma números normales en números pequeños.
    String cambio = "";
    String numStr = Integer.toString(numero);
    for (char digito : numStr.toCharArray()) {
      cambio += this.numeritos[digito - '0'];
    }
    return cambio;
  }

  /**
   * El método printPowerUpScreen imprime un mapa (matriz) en la salida estándar
   * con sus respectivas coordenadas.
   *
   * @param matrix Recibe un mapa (matriz).
   */
  public void printPowerUpScreen(char[][] matrix) {
    // Imprime el mapa actual del juego, pero con números para
    // ayudar a visualizar las coordenadas del PowerUp.

    System.out.print("  "); // Empieza con dos espacios para alinear los numeros inferiores
    for (int i = 0; i < matrix[0].length; i++) {
      System.out.print(transformNumber(i));
    }
    System.out.print("🅇");
    System.out.println();

    // Imprime el mapa (y-axis) con los numeros transformados
    for (int i = 0; i < matrix.length; i++) {
      System.out.print(transformNumber(i) + " ");
      for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + "");
      }
      System.out.println();
    }
    System.out.println("🅈");

  }

  /**
   * El método powerOnMap recibe un mapa (matriz) y permite determinar si el ícono del
   * powerup se encuentra en dicho mapa (matriz).
   *
   * @param matrix Recibe un mapa (matriz).
   * @return Duelve un true si el ícono sigue en el mapa o un false si el ícono
   ya no está en el mapa.
   */
  public boolean powerOnMap(char[][] matrix) {
    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[i].length; j++) {
        if (matrix[i][j] == '♥') {
          return true;
        }
      }
    }

    return false;
  }
}