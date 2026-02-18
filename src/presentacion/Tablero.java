// presentacion/Tablero.java
package presentacion;

public class Tablero {

    private String[][] board;

    public Tablero() {
        board = new String[8][8];
        IniciarBoard();
    }

    private void IniciarBoard() {

        for (int i = 0; i < 8; i++) {
            board[1][i] = "pn"; // Peones negros
            board[6][i] = "pb"; // Peones blancos
        }

        board[0][0] = "tn";
        board[0][7] = "tn";
        board[7][0] = "tb";
        board[7][7] = "tb";
    }

    public String getCasilla(int x, int y) {
        return board[x][y];
    }

    public void setCasilla(int x, int y, String valor) {
        board[x][y] = valor;
    }

    public void printBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == null) {
                    System.out.print("-- ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
