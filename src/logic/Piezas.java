// logic/Piezas.java
package logic;

import presentacion.Tablero;

public abstract class Piezas {

    protected String color; // "blanco" o "negro"

    public Piezas(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract boolean MovValido(int inicioX, int inicioY, int finalX, int finalY, Tablero tablero);
}
