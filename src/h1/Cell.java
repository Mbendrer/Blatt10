package h1;

public class Cell {

	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;



	//getter
	public int getIndexRow() {
		return indexRow;
	}

	public int getIndexCol() {
		return indexCol;
	}

	public boolean getAlive() {
		return alive;
	}

	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}

	public boolean getIsAliveNextGen() {
		return isAliveNextGen;
	}


	//setter
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}

	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}

	public void setAlive(boolean alive) {
		this.alive = alive;
	}

	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}

	public void setIsAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}


	//Konstruktoren
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
		this.numLivingNeighbors = 0;
		this.isAliveNextGen = false;
	}
	

	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.numLivingNeighbors = 0;
		this.isAliveNextGen = false;
	}


	//Methoden
	public void countLivingNeighbors(Cell[][] gridArray) {
		int counter = 0;


		for (int i = indexRow -1; i <= indexRow +1; i++) {
			for(int j = indexCol - 1; j <= indexCol + 1; j++) {

				if ( i == indexRow && j == indexCol) {
					continue;

				}

				if (i >= 0 && i < gridArray.length && j >= 0 && j < gridArray[i].length) {
					if (gridArray[i][j].getAlive() ) {
						counter++;
					}
				}



			}
		}
		numLivingNeighbors = counter;
		decideNextStatus();
	}

	private void decideNextStatus() {
		if ( alive) {
			isAliveNextGen = (numLivingNeighbors == 2 || numLivingNeighbors == 3);

		} else {
			isAliveNextGen = (numLivingNeighbors == 3);
		}
	}



}
