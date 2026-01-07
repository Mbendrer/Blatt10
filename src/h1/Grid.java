package h1;

public class Grid {

	private Cell[][] gridArray;

	//getter
	public Cell[][] getGridArray() {
		return gridArray;
	}

	//setter
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;	
	}

	//Konstruktor
	public Grid(Cell[] cells, int gridRows, int gridCols) {	
		this.gridArray = new Cell[gridRows][gridCols];


		//jeder index wird mit einem objekt also cell gefüllt
		for(int i = 0; i < gridRows; i++) {
			for(int j = 0; j < gridCols; j++) {
				this.gridArray[i][j]= new Cell(i, j, false); 
			}
		}

		//cell c weil cells[i] ist vom typ cell nicht int
		//nimm die cell c und rufe ihre methode getrow auf
		//ints speichern die indexe von cells array mit richtigen positionen die passen sollen
		if (cells!=null) {
			for (int i = 0; i < cells.length; i++) {
				Cell c = cells[i];
				int row = c.getIndexRow();
				int col = c.getIndexCol();

				//checken ob position/indexe überhaupt im grid array sind 
				if (row>=0 && row < gridRows && col >= 0 && col < gridCols)	{
					gridArray[row][col].setAlive(true);
				}
			}
		}

		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}

	}


	//nachbarn werden gezählt
	public void computeNextGen() {
		for (int i = 0; i < gridArray.length; i++) {
			for(int j = 0; j< gridArray[i].length; j++) {
				Cell c = gridArray[i][j];
				c.countLivingNeighbors(gridArray);
			}
		}
		


		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				Cell c = gridArray[i][j];
				c.setAlive(c.getIsAliveNextGen());
			}
		}
		for (int i = 0; i < gridArray.length; i++) {
			for (int j = 0; j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		
		}
	}

	public void computeGeneration(int n) {
		if (n > 0) {
			for (int i = 0; i < n; i++) {
				computeNextGen();
			}
		}



	}


}
