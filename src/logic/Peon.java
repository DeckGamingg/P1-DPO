// logic/Peon.java
package logic;

import presentacion.Tablero;

public class Peon extends Piezas {

    public Peon(String color) {
        super(color);
    }

    @Override
    public boolean MovValido(int inicioX, int inicioY, int finalX, int finalY, Tablero tablero) {

        int direccion;

        if (color.equals("blanco")) {
            direccion = -1;
        } else {
            direccion = 1;
        }

        // Movimiento de 1 hacia adelante
        if (finalX == inicioX + direccion && finalY == inicioY) {
            if (tablero.getCasilla(finalX, finalY) == null) {
                return true;
            }
        }

        // Movimiento inicial de 2
        if (color.equals("blanco") && inicioX == 6) {
            if (finalX == inicioX - 2 && finalY == inicioY &&
                tablero.getCasilla(finalX, finalY) == null &&
                tablero.getCasilla(inicioX - 1, inicioY) == null) {
                return true;
            }
        }

        if (color.equals("negro") && inicioX == 1) {
            if (finalX == inicioX + 2 && finalY == inicioY &&
                tablero.getCasilla(finalX, finalY) == null &&
                tablero.getCasilla(inicioX + 1, inicioY) == null) {
                return true;
            }
        }

        return false;
    }
}


}
