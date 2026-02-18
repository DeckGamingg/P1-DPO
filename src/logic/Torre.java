// logic/Torre.java
package logic;

import presentacion.Tablero;

public class Torre extends Piezas {

    public Torre(String color) {
        super(color);
    }

    @Override
    public boolean MovValido(int inicioX, int inicioY, int finalX, int finalY, Tablero tablero) {

        // Movimiento horizontal
        if (inicioX == finalX && inicioY != finalY) {

            int paso;

            if (finalY > inicioY) {
                paso = 1;
            } else {
                paso = -1;
            }

            for (int y = inicioY + paso; y != finalY; y += paso) {
                if (tablero.getCasilla(inicioX, y) != null) {
                    return false;
                }
            }

            return true;
        }

        // Movimiento vertical
        if (inicioY == finalY && inicioX != finalX) {

            int paso;

            if (finalX > inicioX) {
                paso = 1;
            } else {
                paso = -1;
            }

            for (int x = inicioX + paso; x != finalX; x += paso) {
                if (tablero.getCasilla(x, inicioY) != null) {
                    return false;
                }
            }

            return true;
        }

        return false;
    }
}
