package tictactoe;
/**@author 1
 * 
 */
import tictactoe.SquareModel;

/**
 * This is a model/framework that will set parameters for the magic square and
 * how it should behave.
 */
public class TicTacToeModel extends SquareModel {

	/* This creates the array for the rest of the project */
	private String[][] board;

	/* This sets the dimension of the square */
	private int size;
	/* Declares the Current player either "X" or"O" */
	private String player;

	/**
	 * This is a generic constructor for the magic square
	 */
	public TicTacToeModel() {
		this(3);

	}

	/*
	 * This is a magic Square constructor that can set it to whatever the size the
	 * user wants
	 */
	public TicTacToeModel(int size) {
		setSize(size);
		this.player = "X"; // This is what the first person starts as.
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
		board = new String[newSize][newSize];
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
				board[r][c] = null;
			}
		}
		this.player = "X"; // Resets to start as the first player on clear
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
		String value = board[row][col];
		if (value == null) {
			return ""; // Return an empty string if cell is empty
		} else {
			return value; // Return cell content as string.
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
		// checks if the value is taken or not
		if (!old.isEmpty()) {
			return;
		}
		// First we check if the game is over, if so we just return
		if (checkWin("X") || checkWin("O")) {
			return;
		}
		// now since the check
		// will allow whatever position the player sets a value at.
		board[row][col] = this.player;
		boolean gameWon = checkWin(this.player);
		// boolean for if their is a draw and if their is
		boolean gameDraw = !gameWon && isBoardFull();

		// if game isn't over and game has not been won
		// Then it will set the
		if (!gameWon && !gameDraw) {
			if (this.player.equals("X")) {
				// this switches the player to now be the other one
				this.player = ("O");
			}
			// this checks who the player is to now be the other one
			else if (this.player.equals("O")) {
				// changes them to now be the other one
				this.player = ("X");
			}
		}
		// this fires the property change
		pcs.firePropertyChange("cell", old, getValueAt(row, col));
	}

	/**
	 * Gets the title that is declared
	 * 
	 * @return "Magic Squares a.k.a Abracadabra "
	 */
	@Override
	public String getTitle() {
		return "Tic-Tac-Toe";
	}

	/**
	 * Get feedback describing the current square.
	 * 
	 * @return text describing incomplete, magic, normal magic, or not magic
	 */
	@Override
	public String getFeedback() {
		if (checkWin("O")) {
			return "Player O wins";
		}else if (checkWin("X")) {
			return "Player X wins";
		}
		else if (isBoardFull()) {
			return "Ya Drawed";
		} else if (player.equals("X")) {
			return "Player X's turn";
			// Check if X or O won and then after you check who won
			// Last Case is if it's a draw
		} else if (player.equals("O")) {
			return "Player O's turn";

		}
		return "Game still in progresssion...";
	}

	/**
	 * Check whether the square is magic. All rows, columns, and both diagonals must
	 * have the same sum.
	 * 
	 * @return true if magic, false otherwise
	 */
	public boolean checkWin(String player) {
		// Checks for the checkRow condition being true for rows
		for (int r = 0; r < size; r++) {
			if (checkRow(r, player)) {
				return true;
			}
		}
		// This iterates through columns, and if the index's column sum is not equal to
		// target return false

		for (int c = 0; c < size; c++) {
			if (checkCol(c, player)) {
				return true;
			}
		}
		// this checks if it's either one of the diag's as either one will constitute as
		// a win.
		if (checkDiag1(player) || checkDiag2(player)) {
			return true;
		}
		return false;
	}

	
	/**
	 * 
	 * @param player the person who has inputed the string either "X" or "O"
	 * @return a boolean if it's true or false
	 */
	private boolean checkDiag1(String player) {
		for (int i = 0; i < size; i++) {
			if (!player.equals(board[i][i])) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Checks if the player one from top-right o bottom left
	 * 
	 * @param player whichever player is currently selecting
	 * @return returns ture for if the
	 */
	private boolean checkDiag2(String player) {
		for (int i = 0; i < size; i++) {
			if (!player.equals(board[i][size - 1 - i])) {
				return false;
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
	private boolean checkRow(int r, String player) {
		for (int c = 0; c < size; c++) {
			if (!player.equals(board[r][c])) {
				return false;
			}

		}
		return true;
	}

	/**
	 * Calculates what the sum if of the column by iterating through
	 * 
	 * @param c index of column
	 * @return sum of the specific column being iterated through
	 */
	private boolean checkCol(int c, String player) {
		for (int r = 0; r < size; r++) {
			if (!player.equals(board[r][c])) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Checks if the board is full of cells.
	 * 
	 * @return
	 */
	private boolean isBoardFull() {
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				if (board[r][c] == null || board[r][c].isEmpty()) {
					return false; // the cells still were without occupancy
				}
			}
		}
		return true; // the cells were in fact filled.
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