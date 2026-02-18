package presentacion;
public class Tablero {
   private String[][] board;
   public Tablero() {
       board = new String[8][8];
       IniciarBoard();
   }
   private void IniciarBoard() {
       
       for (int i = 0; i < 8; i++) {
           board[1][i] = "pn"; // Negras
           board[6][i] = "pb"; // Blancas
       }

   }
   public void printBoard() {
       for (int i = 0; i < 8; i++) {
           for (int j = 0; j < 8; j++) {
               System.out.print(board[i][j] + " ");
           }
           System.out.println();
       }
   }
}