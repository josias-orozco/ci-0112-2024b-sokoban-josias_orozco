import java.util.Scanner;
//import java.io.File;
//import java.io.FileNotFoundException;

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

    private int rows;
    private int columns;
    // private String location; //
    // "C:/Users/jolwy/OneDrive/Desktop/Programación/dev/ci-0112-2024-sokovan-josias_orozco/proyecto_sokovan/data/level01.txt";
    private char[][] board;
    public int id;
    private Scanner input;
    public int startX;
    public int startY;

    public Map(String path) {
        loadLevel(path);

    }

    private void loadLevel(String path) {
        // try {
        // File file = new File(location);
        this.input = new Scanner(System.in);

        this.rows = input.nextInt();
        this.columns = input.nextInt();
        this.id = input.nextInt();
        this.startX = input.nextInt();
        this.startY = input.nextInt();

        board = new char[this.rows][this.columns];
        input.nextLine();

        for (int i = 0; i < this.rows; i++) {
            String aux = input.nextLine();

            for (int j = 0; j < this.columns; j++) {
                board[i][j] = aux.charAt(j);
            }
        }

    } // catch (FileNotFoundException e) {
      // e.printStackTrace();
      // }
      // }

    public void printLevel() {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                System.out.print(board[i][j]);

            }
            System.out.println();
        }
    }

    public int getRows() {
        return this.rows;
    }

    public int getColumns() {
        return this.columns;
    }

    public void playerMovement(char movement, boolean hayCaja) {
        char aux;
        if (hayCaja) {

        }

        // Movimiento si no hay una caja (faltan cosas)
        else if (!hayCaja) {
            switch (movement) {
                case 'W':
                    aux = this.board[this.startY - 1][this.startX];
                    this.board[this.startY - 1][this.startX] = this.board[this.startY][this.startX];
                    this.board[this.startY][this.startX] = aux;

                    this.startY -= 1;
                    break;

                case 'A':
                    aux = this.board[this.startY][this.startX - 1];
                    this.board[this.startY][this.startX - 1] = this.board[this.startY][this.startX];
                    this.board[this.startY][this.startX] = aux;

                    this.startX -= 1;
                    break;

                case 'S':
                    aux = this.board[this.startY + 1][this.startX];
                    this.board[this.startY + 1][this.startX] = this.board[this.startY][this.startX];
                    this.board[this.startY][this.startX] = aux;

                    this.startY += 1;
                    break;

                case 'D':
                    aux = this.board[this.startY][this.startX + 1];
                    this.board[this.startY][this.startX + 1] = this.board[this.startY][this.startX];
                    this.board[this.startY][this.startX] = aux;

                    this.startX += 1;

            }
        }
    }

}