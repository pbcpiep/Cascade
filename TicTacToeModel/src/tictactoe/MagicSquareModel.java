package tictactoe;
/**@author 1
 * 
 */
/**
 * This is a model/framework that will set parameters for the magic square and
 * how it should behave.
 */
public class MagicSquareModel extends SquareModel {

	/**
	 * This creates the array for the rest of the project
	 */
	private Integer[][] array;

	/**
	 * This sets the dimension of the square
	 */
	private int size;

	/**
	 * This is a generic constructor for the magic square
	 */
	public MagicSquareModel() {
		this(3);
	}

	/*
	 * This is a magic Square constructor that can set it to whatever the size the
	 * user wants
	 */
	public MagicSquareModel(int size) {
		setSize(size);
	}

	/**
	 *
	 * This sets the size of the magic square only if it's greater than 0
	 * 
	 */
	@Override
	public void setSize(int newSize) {
		if (newSize <= 0) {
			throw new IllegalArgumentException("Size must be non negative");
		}
		int old = this.size;
		this.size = newSize;
		array = new Integer[newSize][newSize];
		pcs.firePropertyChange("size", old, newSize);
	}

	/**
	 * Gets the current size of the square
	 * 
	 * @return the size of the square
	 */
	@Override
	public int getSize() {
		return size;
	}

	/**
	 * Makes the entire square empty by clearing each one by setting it to null
	 */
	@Override
	public void clear() {
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				array[r][c] = null;
			}
		}
		pcs.firePropertyChange("clear", null, null);
	}

	/**
	 * Gets the value of the given cell in the form of a string. Returns empty
	 * string if the value is empty.
	 * 
	 * @param row index of row
	 * @param col index of column
	 * @return value as string or if it's empty it is null
	 */
	@Override
	public String getValueAt(int row, int col) {
		check(row, col);
		Integer value = array[row][col];
		if (value == null) {
			return ""; // Return an empty string if cell is empty
		} else {
			return value.toString(); // Return the number as a string
		}
	}

	/**
	 * sets whatever value at the specific cell from it's type string. if it's
	 * invalid then its ignored and If it's empty it clears the cell.
	 * 
	 * @param s   the string inputed
	 * @param row index for row
	 * @param col index for column
	 */
	@Override
	public void setValueAt(String s, int row, int col) {
		check(row, col);
		String old = getValueAt(row, col);

		if (s == null) {
			return;
		}
		s = s.trim();

		if (s.isEmpty()) {
			array[row][col] = null;
		} else {
			try {
				int v = Integer.parseInt(s);
				array[row][col] = v;
			} catch (NumberFormatException e) {
				return; // ignore invalid input
			}
		}

		pcs.firePropertyChange("cell", old, getValueAt(row, col));
	}

	/**
	 * Gets the title that is declared
	 * 
	 * @return "Magic Squares a.k.a Abracadabra "
	 */
	@Override
	public String getTitle() {
		return "Magic Squares a.k.a Abracadabra ";
	}

	/**
	 * Get feedback describing the current square.
	 * 
	 * @return text describing incomplete, magic, normal magic, or not magic
	 */
	@Override
	public String getFeedback() {
		if (!isComplete()) {
			return "Square is not Complete";
		}
		if (isNormalMagic()) {
			return "This is a Normal Magic Square";
		}
		if (isMagic()) {
			return "This is a Magic Square";
		}
		return "Not a Magic or Normal Magic Square.";
	}

	/**
	 * Check whether the square is magic. All rows, columns, and both diagonals must
	 * have the same sum.
	 * 
	 * @return true if magic, false otherwise
	 */
	public boolean isMagic() {
		if (!isComplete()) {
			return false;
		}
		// This initializes our target to be our row sum's first index
		int target = rowSum(0);

		for (int r = 0; r < size; r++) {
			if (rowSum(r) != target) {
				return false;
			}
		}
		// This iterates through columns, and if the index's column sum is not eaul to
		// target return false

		for (int c = 0; c < size; c++) {
			if (colSum(c) != target) {
				return false;
			}
		}
		// Check's the main diagonal(top-left to the bottom-right corner)
		long diag1Sum = 0;
		for (int i = 0; i < this.size; i++) {
			// diag1Sum += array[i][i];
			diag1Sum += this.array[i][i];
		}
		// Exit's early if the first diagonal fails
		if (diag1Sum != target) {
			return false;
		}
		// Check's the anti-diagonal(top-right to bottom-left corner)
		long diag2Sum = 0;
		for (int i = 0; i < this.size; i++) {
			// diag2Sum += array[i][size - 1 - i];
			diag2Sum += this.array[i][this.size - 1 - i];
		}

		return diag1Sum == target && diag2Sum == target;
	}

	/**
	 * Diagnoses the square to see if it's a normal magic square using each number
	 * from 1 to the size of n*n only once
	 *
	 * @return true if it found square to be NormalMagic and false if it's not
	 *         normal.
	 */
	public boolean isNormalMagic() {
		if (!isMagic()) {
			return false;
		}

		int max = size * size;
		boolean[] seen = new boolean[max + 1];

		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				int v = array[r][c];
				if (v < 1 || v > max || seen[v]) {
					return false;
				}
				seen[v] = true;
			}
		}
		return true;
	}

	/**
	 * Looks to see if the cells are filled deeming it to not be null If not then
	 * return false
	 * 
	 * @return true when the square is deemed completed. Returns false if not
	 *         complete
	 */
	private boolean isComplete() {
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				if (array[r][c] == null) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * Calculate the sum of the row
	 * 
	 * @param r index o the row
	 * @return sum of the row that we were analyzing
	 */
	private int rowSum(int r) {
		int sum = 0;
		for (int c = 0; c < size; c++) {
			sum += array[r][c];
		}
		return sum;
	}

	/**
	 * Calculates what the sum if of the column by iterating through
	 * 
	 * @param c index of column
	 * @return sum of the specific column being iterated through
	 */
	private int colSum(int c) {
		int sum = 0;
		for (int r = 0; r < size; r++) {
			sum += array[r][c];
		}
		return sum;
	}

	/**
	 * Checks that the row and column are in the desired range.
	 * 
	 * @param r index of row
	 * @param c index of column
	 */
	private void check(int r, int c) {
		if (r < 0 || r >= size || c < 0 || c >= size) {
			throw new IndexOutOfBoundsException();
		}
	}
}