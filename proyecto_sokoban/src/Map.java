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
    public char[][] board;
    private int rows;
    private int columns;
    public int id;
    public int posX;
    public int posY;

    public Map(final String path) {
        loadLevel(path);
        playerPosition();
    }

    private void loadLevel(final String path) {
        try {
            File file = new File(location);
            this.input = new Scanner(System.in);

            this.rows = input.nextInt();
            this.columns = input.nextInt();
            this.id = input.nextInt();
            // this.startX = input.nextInt();
            // this.startY = input.nextInt();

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

    public void playerPosition() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (board[i][j] == '☻') {
                    this.rows = i;
                    this.columns = j;
                }
            }
        }

    }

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
        char caja;
        // Movimiento si hay una caja adyacente al jugador.
        if (hayCaja) {
            switch (movement) {
                case 'W':

            }
        }

        // Movimiento si no hay una caja (faltan cosas)
        else if (!hayCaja) {
            switch (movement) {
                case 'W':
                    aux = this.board[this.posY - 1][this.posX];
                    this.board[this.posY - 1][this.posX] = this.board[this.posY][this.posX];
                    this.board[this.posY][this.posX] = aux;

                    this.posY -= 1;
                    break;

                case 'A':
                    aux = this.board[this.posY][this.posX - 1];
                    this.board[this.posY][this.posX - 1] = this.board[this.posY][this.posX];
                    this.board[this.posY][this.posX] = aux;

                    this.posX -= 1;
                    break;

                case 'S':
                    aux = this.board[this.posY + 1][this.posX];
                    this.board[this.posY + 1][this.posX] = this.board[this.posY][this.posX];
                    this.board[this.posY][this.posX] = aux;

                    this.posY += 1;
                    break;

                case 'D':
                    aux = this.board[this.posY][this.posX + 1];
                    this.board[this.posY][this.posX + 1] = this.board[this.posY][this.posX];
                    this.board[this.posY][this.posX] = aux;

                    this.posX += 1;

            }
        }
    }

}