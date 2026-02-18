package logic;

public abstract class Piezas {
	
	//movimientos posibles
	
	protected double movimientos;
	
	public Piezas (int movimientos) {
		
		int Xp = 1;
		int Xn = -1;
		int Yp = 1;
		int Yn = -1;
		
		int norte = Yp;
		int sur= Yn;
		int este = Xp;
		int oeste = Xn;
		
		int posicion = 0;
		
	}

	public int getMovimientos() {
		return (int) movimientos;
	}

	public void setMovimientos(int movimientos) {
		this.movimientos = movimientos;
	}
	
	
	

}
