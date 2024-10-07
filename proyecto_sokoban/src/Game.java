import java.util.Scanner;

/**
 * 
 * Clase Game se encarga de la ejecucion y el control de los movimientos del
 * jugador, su powerup y el manejo de los movimientos previos del jugador.
 * 
 * @author Josías Orozco
 * @version 1.0
 * 
 */
public class Game {

  // Atributos de la clase.
  private Map map;
  private int movementCounter = 0;
  private Scanner input;
  public char[][] mapMatrix;
  private MapStates mapState = new MapStates();
  private int[][] winSpots;
  private int levelId = 0;
  private int playerX;
  private int playerY;
  private int nextX;
  private int nextY;
  private boolean changeMap = false;

  // Constructor de la clase.
  public Game() {
    input = new Scanner(System.in);
    
  }

  // Metodo donde corre el juego.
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
      //printLevel(); 
      System.out.println("\n" + "Movimientos: " + this.movementCounter);

      if(this.levelId == 2 && this.changeMap == true){
        this.map = new Map("data/level02.txt");
        this.changeMap = false;
        this.winSpots = map.getButtonPositions();
        this.movementCounter = 0;

        cleanConsole();
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
      ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⣤⣿⠛⣿⠀⠀⠀⠀⣤⣿⢻⡇⠀
      ⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⠀⠀⣤⣿⡛⠀⣤⣿⣿⣤⣤⣿⣿⣤⢸⡇⠀
      ⠀⠀    ⠀⠀⠀⠀⠀⠀⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀
          ⠀⠀⠀⠀⠀⠀⠀⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀   ¡Felicidades! Completaste el primer nivel.
          ⢠⣼⣿⣿⣿⣿⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷    Presiona ENTER para continuar
          ⢸⣿⣿⡟⠛⠛⢿⣿⣿⣿⣿⣿⣿⣿⣤⣤⣤⣿⣿⣿⣿⣤⣤⣼⣿⣿
          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠋⠀

            """);
        input.nextLine();
        String skip = input.nextLine();
        
        continue;
      }

      else if (this.levelId == 3 && this.changeMap == true){
        this.map = new Map("data/level03.txt");
        this.changeMap = false;
        this.winSpots = map.getButtonPositions();
        this.movementCounter = 0;

        cleanConsole();
        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
      ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⣤⣿⠛⣿⠀⠀⠀⠀⣤⣿⢻⡇⠀
      ⠀⠀⠀⠀⠀⠀    ⠀⠀⠀⠀⠀⣤⣿⡛⠀⣤⣿⣿⣤⣤⣿⣿⣤⢸⡇⠀
      ⠀⠀    ⠀⠀⠀⠀⠀⠀⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀
          ⠀⠀⠀⠀⠀⠀⠀⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀   ¡Felicidades! Completaste el segundo nivel.
          ⢠⣼⣿⣿⣿⣿⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷    Presiona ENTER para continuar
          ⢸⣿⣿⡟⠛⠛⢿⣿⣿⣿⣿⣿⣿⣿⣤⣤⣤⣿⣿⣿⣿⣤⣤⣼⣿⣿
          ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠋⠀

            """);
        input.nextLine();
        String skip = input.nextLine();  
        
        continue;
      } 
      
      if(checkIfWin() && this.levelId<4){
        this.levelId += 1;
        this.changeMap = true;

        continue;
      } else if(this.levelId>=4){
        cleanConsole();

        System.out.println("""
            ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⢀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⣀⣤⣴⠶⠿⠛⠛⠛⠛⠛⠛⠛⠿⠷⣶⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⣠⡾⠟⠛⠛⠛⠿⣦⣄⠀⣠⣴⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠻⢷⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⣼⡟⠀⠀⠀⠀⠀⠀⠈⢙⡿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢿⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⢰⣿⠀⠀⠀⠀⠀⠀⠀⠀⠉⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠙⢿⣦⠀⠀⠀⠀⠀⠀⠀⠀
⢸⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡎⠉⢱⡀⠀⠀⠀⠀⡜⠁⠹⡄⠀⠀⠀⠀⠀⠀⠀⠀⠹⣷⡀⠀⠀⠀⠀⠀⠀
⠈⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡇⠀⢸⡇⠀⠀⠀⢰⡇⠀⢠⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣷⡀⠀⠀⠀⠀⠀
⠀⢹⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣶⣿⡇⠀⠀⠀⢸⣿⣶⣾⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣧⠀⠀⠀⠀⠀¡Felicidades! Completaste el tercer nivel y ganaste el juego.
⠀⠀⢻⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⡇⠀⠀⠀⠸⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣆⠀⠀⠀⠀ Presiona ENTER para volver al menú principal.
⠀⠀⠀⠹⣷⡴⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⠁⠀⠀⠀⠀⢿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣷⡀⠀⠀
⠀⠀⠀⠀⢸⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠛⠁⢠⣶⣶⣶⣦⠈⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣷⡀⠀
⠀⠀⠀⠀⢸⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣏⠀⢈⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣇⠀
⠀⠀⠀⠀⠘⣿⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠀
⠀⠀⠀⠀⠀⢹⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⡟⠀
⠀⠀⠀⠀⠀⠀⢿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣄⠀⠀⠀⣀⣴⡿⠁⠀
⠀⠀⠀⠀⠀⠀⣸⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣨⣿⣿⡛⠛⠉⠀⠀⠀
⠀⠀⠀⢀⣴⣿⠋⠁⠙⢧⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠏⠈⠙⠻⣶⣄⠀⠀⠀
⠀⢀⣴⣿⣯⣴⡆⠀⠀⠀⠙⢦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⠟⠁⠀⠀⢰⣶⣬⣻⣷⡀⠀
⠀⣾⠏⢸⣿⠿⠃⠀⠀⠀⠀⠀⠙⠳⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⠶⠋⠀⠀⠀⠀⠀⠈⠻⢿⡿⠹⣿⡀
⢸⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠲⢦⣤⣤⣀⣀⠀⢀⣀⣠⣤⣤⠶⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣹⡇
⠀⠻⣷⣄⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣠⣬⣿⠟⠛⠻⣿⣯⣥⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣴⡿⠃
⠀⠀⠀⠉⠛⠛⠿⠿⠶⠶⠶⠶⠶⠿⠿⠿⠟⠛⠛⠋⠉⠀⠀⠀⠀⠀⠉⠉⠛⠛⠻⠿⠿⠿⠶⠶⠶⠶⠶⠾⠿⠛⠛⠋⠁⠀⠀
            """);
        this.input.nextLine();
        String skip = this.input.nextLine();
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
        
        case 'R':
          map.replaceMap(mapState.getStates()); // verificar esto
          this.movementCounter += 1;
          continue;
        
        case 'X':

          if(this.levelId == 1){
            this.map = new Map("data/level01.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;

            continue;

          }

          else if(this.levelId == 2){
            this.map = new Map("data/level02.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;
            continue;

          }
          else if(this.levelId == 3){
            this.map = new Map("data/level03.txt");
            this.winSpots = map.getButtonPositions();
            this.movementCounter = 0;
            continue;

          }
          else{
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
      if (mapMatrix[this.nextY][this.nextX] == '#') {
        continue;
      }

      // Si la siguiente casilla es una caja.
      if (mapMatrix[this.nextY][this.nextX] == '▪') {
        int nextCajaX = this.nextX + (this.nextX - playerX);
        int nextCajaY = this.nextY + (this.nextY - playerY);

        if (mapMatrix[nextCajaY][nextCajaX] != '#' && mapMatrix[nextCajaY][nextCajaX] != '▪') {
          char[][] guardado = new char[map.getRows()][map.getColumns()];
          for (int i=0; i<map.getRows(); i++){
            for (int j=0; j<map.getColumns(); j++){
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
          for (int i=0; i<map.getRows(); i++){
            for (int j=0; j<map.getColumns(); j++){
              guardado[i][j] = this.mapMatrix[i][j];
            }
          }
        mapState.setStates(guardado);
        map.playerMovement(movementKey, false); 
        this.movementCounter += 1;

      }

    }

  }

  public void printLevel() {
    for (int i = 0; i < map.getRows(); i++) {
      for (int j = 0; j < map.getColumns(); j++) {
        System.out.print(mapMatrix[i][j]);

      }
      System.out.println();
    }
  }

  public boolean checkIfWin(){
    int boxesOnButtons = 0;
    for (int i=0; i<map.getButtonAmount(); i++){
      
        if(mapMatrix[winSpots[i][0]][winSpots[i][1]] == '▪'){
          boxesOnButtons += 1;
        }
        
        if(boxesOnButtons == map.getButtonAmount()){
          return true;
        }
    }
    return false;
  }

  public void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();

  }
}
