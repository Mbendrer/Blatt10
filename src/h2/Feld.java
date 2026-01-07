package h2;

public class Feld {

	private boolean boese;
	private char direction;

	//getter
	public boolean getBoese() {
		return boese;
	}


	public char getDirection() {
		return direction;
	}

	//setter
	public void setBoese(boolean boese) {
		this.boese = boese;
	}

	public void setDirection(char direction) {
		this.direction = direction;
	}


	//Konstruktor 
	public Feld(boolean boese, char direction) {
		this.boese = boese;
		this.direction = direction;
	}

	
	
}
