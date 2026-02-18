package logic;

public abstract class Piezas {
	String color;
	
	public Piezas (String color) {
		this.color = color;
		
	}
	
	//movimientos posibles
	public abstract boolean MovValido(int InicioX, int InicioY, int FinalX, int FinalY, Tablero);
	
