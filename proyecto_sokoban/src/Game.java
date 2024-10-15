import java.util.Scanner;

/** 
 * La clase Game se encarga de manejar los movimientos del jugador, además de los 
 * distintos controles del juego.
 *
 * @author Josías Orozco Rivera
 * @version 1.0
 */
public class Game {


  /**
   * map es un atributo de tipo Map que permite el acceso a los diferentes
   * métodos relacionados a un nivel específico del juego Sokoban.
   */
  private Map map;

  /**
   * mapMatrix es una matriz de tipo char que permite almacenar localmente la
   * matriz (mapa) del nivel actual para poder modificarla.
   */
  private char[][] mapMatrix;

  /**
   * winSpots es una matriz de tipo int que permite almacenar las coordenadas de
   * los lugares en los que las cajas deben colocarse para completar el nivel.
   */
  private int[][] winSpots;

  /**
   * mapState es un atributo de tipo MapStates,
   * el cual permite almacenar y obtener los movimientos del jugador.
   */
  private MapStates mapState;

  /**
   * power es un atributo de tipo PowerUp que constituye el powerup del juego Sokoban. 
   * Ṕermite, mediante la implementación de sus metodos, la incorporación
   * del poder dentro del juego.
   */
  private PowerUp power;

  /**
   * movementCounter es un atributo de tipo int que permite almacenar la cantidad de 
   * movimientos realizados en un nivel.
   */
  private int movementCounter = 0;

  /**
   * levelId es un atributo de tipo int que permite identificar el 
   * nivel actual del juego Sokoban.
   */
  private int levelId = 0;

  /**
   * playerX es un atributo de tipo int que permite almacenar la posición
   * en el X axis (columnas) del jugador.
   */
  private int playerX;

  /**
   * playerY es un atributo de tipo int que permite almacenar la posición
   * en el Y axis (filas) del jugador.
   */
  private int playerY;

  /**
   * nextX es un atributo de tipo int que permite almacenar la coordenada de 
   * un movimiento hacia una dirección específica para la validación del mismo.
   */
  private int nextX;

  /**
   * nextY es un atributo de tipo int que permite almacenar la coordenada de
   * un movimiento hacia una dirección específica para la validación del mismo.
   */
  private int nextY;

  /**
   * changeMap es un atributo de tipo boolean que permite determinar si el mapa
   * puede ser cambiado o no, dependiendo de su valor verdadero o falso, respectivamente.
   */
  private boolean changeMap = false;

  /**
   * powerUpState es un atributo de tipo boolean que permite determinar si el ícono
   * del powerup sigue en el mapa, dependiendo de su valor verdadero o falso.
   */
  private boolean powerUpState = false;

  /**
   * input es un atributo de tipo Scanner que permite la lectura de datos desde 
   * la entrada estándar.
   */
  private Scanner input;

  /**
   * Constructor de la clase. Inicializa el objeto tipo Scanner, el objeto tipo power
   * y el objeto tipo mapState.
   */
  public Game() {
    this.input = new Scanner(System.in);
    this.power = new PowerUp();
    this.mapState = new MapStates();
  }

  /**
   * startGame es el método principal del juego Sokoban. Se encarga de manejar las
   * funciones principales del juego, así como el manejor de los controles del jugador.
   */
  public void startGame() {
    this.map = new Map("data/level01.txt");
    this.mapMatrix = new char[map.getRows()][map.getColumns()];
    this.winSpots = map.getButtonPositions();
    this.levelId += 1;

    while (true) {
      this.mapMatrix = map.getMatrix();
      this.playerX = map.getPosX();
      this.playerY = map.getPosY();

      cleanConsole();
      printLevel(); 


      this.powerUpState = power.powerOnMap(this.mapMatrix);
      

      System.out.println("\n" + "Movimientos: " + this.movementCounter);
      if (!this.powerUpState) {
        System.out.println("El poder está listo");
      }

      if (this.levelId == 1 && this.changeMap == true) {
        this.map = new Map("data/level01.txt");
        this.changeMap = false;
        this.winSpots = map.getButtonPositions();
        this.movementCounter = 0;

        char[][][] blankState = new char[10][][];
        this.mapState.resetStates(blankState);
        this.mapState.resetCounter();

        this.powerUpState = this.power.powerOnMap(this.map.getMatrix());


        cleanConsole();
        continue;
      }
      if (this.levelId == 2 && this.changeMap == true) {
        this.map = new Map("data/level02.txt");
        this.changeMap = false;
        this.winSpots = map.getButtonPositions();
        final int moveAux = this.movementCounter;
        this.movementCounter = 0;

        char[][][] blankState = new char[10][][];
        this.mapState.resetStates(blankState);
        this.mapState.resetCounter();

        this.powerUpState = this.power.powerOnMap(this.map.getMatrix());


        cleanConsole();
        System.out.println(String.format(""
            +          
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⠀⠀⠀⠀⠀⠀⠀⡄⠀⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣿⠛⣿⠀⠀⠀⠀⣤⣿⢻⡇⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣿⡛⠀⣤⣿⣿⣤⣤⣿⣿⣤⢸⡇⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀   ¡Felicidades! Completaste el primer nivel.\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡗⠀    Te moviste " + moveAux + " veces.\n" +
        "⢠⣼⣿⣿⣿⣿⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷     Presiona ENTER para continuar.\n" +
        "⢸⣿⣿⡟⠛⠛⢿⣿⣿⣿⣿⣿⣿⣿⣤⣤⣤⣿⣿⣿⣿⣤⣤⣼⣿⣿ \n" +
        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠋⠀ \n" +
            ""));
        input.nextLine();
        input.nextLine();
        
        continue;
      } else if (this.levelId == 3 && this.changeMap == true) {

        this.map = new Map("data/level03.txt");
        this.changeMap = false;
        this.winSpots = map.getButtonPositions();
        final int moveAux = this.movementCounter;
        this.movementCounter = 0;

        char[][][] blankState = new char[10][][];
        this.mapState.resetStates(blankState);
        this.mapState.resetCounter();

        this.powerUpState = this.power.powerOnMap(this.map.getMatrix());

        cleanConsole();
        System.out.println(String.format(""+          
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⠀⠀⠀⠀⠀⠀⠀⡄⠀⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣿⠛⣿⠀⠀⠀⠀⣤⣿⢻⡇⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣿⡛⠀⣤⣿⣿⣤⣤⣿⣿⣤⢸⡇⠀\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⠀⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇   ⠀¡Felicidades! Completaste el segundo nivel.\n" +
        " ⠀⠀⠀⠀⠀⠀⠀⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡗⠀    Te moviste " + moveAux + " veces.\n" +
        "⢠⣼⣿⣿⣿⣿⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷     Presiona ENTER para continuar.\n" +
        "⢸⣿⣿⡟⠛⠛⢿⣿⣿⣿⣿⣿⣿⣿⣤⣤⣤⣿⣿⣿⣿⣤⣤⣼⣿⣿ \n" +
        "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠋⠀ \n" +
            ""));

            
        input.nextLine();
        input.nextLine();  
        
        continue;
      } 
      
      if (checkIfWin() && this.levelId < 4) { 
        this.levelId += 1;
        this.changeMap = true;

        continue;
      } else if (this.levelId >= 4) {
        int moveAux = this.movementCounter;
        cleanConsole();

        System.out.println(String.format(""+
        "    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⢀⣤⠤⠤⠴⠤⢤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⡴⠚⠉⠀⠀⠀⠀⠀⠀⠀⠀⠉⠑⠲⣄⠀⠀⠀⠀⠀⠀ \n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠞⢀⣄⠀⠀⣠⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣆⠀⠀⠀  \n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⠀⢠⠏⣾⣠⠎⠀⣸⠁⣸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡆⠀⠀⠀       ¡Felicidades! \n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⢰⠃⣾⣿⡏⠀⢰⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢻⡄⠀⠀ Completaste el tecer nivel en " + moveAux + " movimientos\n" + 
        "  ⠀⠀⠀⠀⠀⠀⠀⣾⠷⠻⠟⠀⠀⠸⣿⠏⠀⠀⢠⣤⣤⣀⣀⠀⠀⠀⠀⠀⠀⠀⢱⠀⠀    y ganaste el juego\n" +
        "  ⢠⡴⢦⣤⣄⠀⡇⠀⠀⠀⢰⣶⣶⡄⠀⠀⠀⠈⠛⠛⠯⠿⠃⠀⠀⠀⠀⠀⠀⢸⡘⠀⠀ \n" +
        "  ⢸⣹⢿⣾⣹⢿⣿⠀⠀⠀⠀⠹⠏⠀⠀⠀⠀⠀⠀⠀⣀⣶⣆⣀⠀⠀⠀⠀⠀⠀⣿⡀⠀ \n" +
        "  ⠘⣭⢷⣫⡽⣯⢿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⢶⣻⠽⣶⣫⣟⣷⡄⠀⠀⠀⠀⠘⢖⡀  \n" +
        "  ⠀⠘⣯⢷⣻⣽⣻⣿⡄⠀⠀⠀⠀⠀⠀⢀⣼⣳⣻⢞⣟⣳⡽⣞⣳⢿⡀⠀⠀⠀⠀⠘⣡  \n" +
        "  ⠀⠀⠈⢯⢷⣞⣷⣻⣿⣄⠀⠀⠀⠀⢠⣿⣳⡽⣳⣟⣾⡳⣿⠽⣯⣟⣧⠀⠀⠀⠀⠀⠸  \n" +
        "  ⠀⠀⠀⠀⠙⢞⣾⣳⢿⣿⣷⢤⠀⠈⢿⣳⣳⢟⣳⡽⣶⣻⣽⡻⣗⣯⠷⡄⠀⠀⠀⠀⡬  \n" +
        "  ⠀⠀⠀⠀⠀⠀⠱⢏⣿⡿⠁⠀⠉⠶⣸⣷⢏⡿⣷⢿⢷⡿⣶⢿⣹⡎⠁⠈⠳⠶⠶⠊⠀  \n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠫⣿⣝⡷⣯⠿⣝⣯⡿⠋⠀⠀⠀⠀⠀⠀⠀⠀  \n" +
        "  ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠛⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀   \n" +
            ""));
        this.input.nextLine();
        this.levelId = 0;
        this.changeMap = true;
        input.nextLine();
        cleanConsole();
        return;

      }
      

      char movementKey = Character.toUpperCase(input.next().charAt(0));

      // Switch que crea una nueva posicion para verificar si es una caja o una pared.
      switch (movementKey) {

        case 'W':
          this.nextX = this.playerX;
          this.nextY = this.playerY - 1;

          break;

        case 'A':
          this.nextX = this.playerX - 1;
          this.nextY = this.playerY;

          break;

        case 'S':
          this.nextX = this.playerX;
          this.nextY = this.playerY + 1;
          
          break;

        case 'D':
          this.nextX = this.playerX + 1;
          this.nextY = this.playerY;
          break;
        
        case 'P':
          if (!this.powerUpState) {
            boolean validInput = false;
            input.nextLine();
            while (!validInput) {
              cleanConsole();
              this.power.printPowerUpScreen(this.mapMatrix);
              
              System.out.println();
              System.out.println("Utilizaste tu poder, puedes teletransportarte.");
              System.out.println("Ingresa dos coordenadas del mapa (x y): ");
              String coordRead = input.nextLine();
              Scanner coordInput = new Scanner(coordRead);
      
              // Inicializa las coordenadas
              int teleportX = 0;
              int teleportY = 0;
      
              // Verifica la entrada
              if (coordInput.hasNextInt()) {
                teleportX = coordInput.nextInt();

                if (coordInput.hasNextInt()) {
                  teleportY = coordInput.nextInt();
                      
                  if (teleportX < map.getColumns() && teleportX >= 0 && teleportY < map.getRows()
                       && teleportX >= 0) {

                    if (this.mapMatrix[teleportY][teleportX] != '#' 
                        && this.mapMatrix[teleportY][teleportX] != '▪'
                        && this.mapMatrix[teleportY][teleportX] != '☻') {

                      map.teleportMove(teleportY, teleportX);
                      validInput = true; // Ambas coordenadas son válidas.
                      this.movementCounter += 1;

                    } else {
                      System.out.println("La posición no es válida.");
                      input.nextLine();
                    }

                  } else {
                    System.out.println("Las coordenadas son inválidas.");
                    input.nextLine();
                  }


                } else {
                  System.out.println("Entrada inválida. Debes ingresar dos números.");
                  input.nextLine();
                }
              } else {
                System.out.println("Entrada inválida. Debes ingresar dos números.");
                input.nextLine();
              }
      
              coordInput.close(); // Cierra el scanner.
            }
      
          } else {
            continue;
          }
          continue;

        case 'R':
          if (mapState.getCounter() > 0) {
            this.movementCounter += 1;
          }
          map.replaceMap(mapState.getStates()); 
          this.powerUpState = power.powerOnMap(this.map.getMatrix());

          continue;
        
        case 'X':

          if (this.levelId == 1) {
            this.map = new Map("data/level01.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;
            this.powerUpState = power.powerOnMap(this.map.getMatrix());

            continue;

          } else if (this.levelId == 2) {
            this.map = new Map("data/level02.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;
            this.powerUpState = power.powerOnMap(this.map.getMatrix());

            continue;

          } else if (this.levelId == 3) {
            this.map = new Map("data/level03.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;
            this.powerUpState = power.powerOnMap(this.map.getMatrix());

            continue;

          } else {
            continue;
          }
        
        case 'F':
          cleanConsole();
          return;
          
        default:
          continue;
      }

      // Si la siguiente casilla es una pared, evita un movimiento y pide un nuevo
      // input.

      if (this.mapMatrix[this.nextY][this.nextX] == '#') {
        continue;
      }

      // Si la siguiente casilla es una caja.
      if (this.mapMatrix[this.nextY][this.nextX] == '▪') {
        int nextCajaX = this.nextX + (this.nextX - this.playerX);
        int nextCajaY = this.nextY + (this.nextY - this.playerY);

        if (this.mapMatrix[nextCajaY][nextCajaX] != '#' && this.mapMatrix[nextCajaY][nextCajaX] 
            != '▪' && this.mapMatrix[nextCajaY][nextCajaX] != '♥') {

          char[][] guardado = new char[map.getRows()][map.getColumns()];
          for (int i = 0; i < map.getRows(); i++) {
            for (int j = 0; j < map.getColumns(); j++) {
              guardado[i][j] = this.mapMatrix[i][j];
            }
          }
          
          
          mapState.setStates(guardado);
          map.playerMovement(movementKey, true); 
          this.movementCounter += 1;
        
        } else {
          continue;

        }

      } else {

        char[][] guardado = new char[map.getRows()][map.getColumns()];

        for (int i = 0; i < map.getRows(); i++) {
          for (int j = 0; j < map.getColumns(); j++) {
            guardado[i][j] = this.mapMatrix[i][j];
          }
        }

        mapState.setStates(guardado);
        map.playerMovement(movementKey, false); 
        this.movementCounter += 1;

      }

    }

  }

  
  /**
   * El método printLevel se encarga de mostrar el mapa en la salida estándar.
   */
  private void printLevel() {
    for (int i = 0; i < map.getRows(); i++) {
      for (int j = 0; j < map.getColumns(); j++) {
        System.out.print(mapMatrix[i][j]);

      }
      System.out.println();
    }
  }

  /**
  * El método checkIfWin verifica si todas las cajas están sobre los botones, 
  * determinando si el jugador ha ganado. Retorna verdadero si ha ganado, 
  * y falso en caso contrario.
  *
  * @return Devuelve verdadero falso.
  */
  private boolean checkIfWin() {
    int boxesOnButtons = 0;
    for (int i = 0; i < map.getButtonAmount(); i++) {
      
      if (mapMatrix[winSpots[i][0]][winSpots[i][1]] == '▪') {
        boxesOnButtons += 1;
      }
        
      if (boxesOnButtons == map.getButtonAmount()) {
        return true;
      }

    }
    return false;
  }

  /**
   * El método cleanConsole permite limpiar la consola (salida estándar).
   */
  public void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();

  }
}
