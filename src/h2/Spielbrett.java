package h2;

public class Spielbrett {

	private Feld [][] brett;
	private int dim;
	
	//getter
	public int getDim() {
		return dim;
	}
	
	public Feld[][] getBrett() {
		return brett;
	}
	
	//setter
	public void setDim(int dim) {
		this.dim = dim;
	}
	
	public void setBrett( Feld [][] brett) {
		this.brett = brett;
	}
	
	
	//konstruktor 
	public Spielbrett(int dim) {
		this.dim = dim;
		brett = new Feld [dim][dim];
	}
	
	
	
}
