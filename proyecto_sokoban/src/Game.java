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
    private Scanner input;
    private char[][] mapMatrix; 
    // private char[][][] mapStates;
    // private int levelId;
    private String path;
    private int playerX;
    private int playerY;
    private int nextX;
    private int nextY;

    // Constructor de la clase.
    public Game() {
        input = new Scanner(System.in);
        // map = new Map("data/level01.txt"); /* falta un path */
    }

    // Metodo donde corre el juego.
    public void startGame() {
        map = new Map("data/level01.txt");
        mapMatrix = new char[map.getRows()][map.getColumns()];

        while (true) {
            mapMatrix = map.getMatrix();
            this.playerX = map.getPosX();
            this.playerY = map.getPosY();
            cleanConsole();
            printLevel();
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

                default:
                    break;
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

                if (mapMatrix[nextCajaY][nextCajaX] != '#' && mapMatrix[nextCajaY][nextCajaX] != '▪' ) {
                    map.playerMovement(movementKey, true); // Falta guardar el estado y verificar el ☼
                }
                else {
                    continue;
                }

            } else {
                map.playerMovement(movementKey, false); // Falta guardar el estado y verificar el ☼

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

    public void cleanConsole(){
        System.out.print("\033[H\033[2J");
        System.out.flush();

    }
}
