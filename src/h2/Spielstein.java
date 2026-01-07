package h2;

public class Spielstein {


	private int currentRow;
	private int currentCol;
	private Spielbrett brett;


	//getter
	public int getCurrentRow() {
		return currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}	

	public Spielbrett getBrett() {
		return brett;
	}	


	//setter
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}


	//Konstruktor
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}


	//methoden
	//position und direction des aktuelles feldes speichern und dann sobald es die äusseren grenzen berührt stopp
	private boolean movesOut() {
		Feld aktuell = brett.getBrett()[currentRow][currentCol];
		char direction = aktuell.getDirection();

		if (direction == 'U' && currentRow == 0) {
			return true;
		}

		if (direction == 'D' && currentRow == brett.getDim()- 1) {
			return true;
		}

		if (direction == 'L' && currentCol == 0) {
			return true;
		}

		if (direction == 'R' && currentCol == brett.getDim() - 1) {
			return true;
		}

		else {
			return false;
		}

	}



	public void go(int n) {


		for (int i = 0; i < n; i++) {

			Feld aktuell = brett.getBrett()[currentRow][currentCol];
			char direction = aktuell.getDirection();

			if (aktuell.getBoese() == true) {
				continue;

			} else {

				if (direction == 'U' && currentRow > 0) {
					currentRow = currentRow - 1;
				}

				if (direction == 'D' && currentRow < brett.getDim() - 1) {
					currentRow++;
				}

				if (direction == 'L' && currentCol > 0) {
					currentCol--;
				}

				if (direction == 'R' && currentCol < brett.getDim() - 1) {
					currentCol++;
				}


			}



		}

	}

}
