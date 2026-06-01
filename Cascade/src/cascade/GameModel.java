package cascade;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class GameModel {
//TODO: 
	/* */
	private Tile[][] board;
	private int size;
	private int scoreP1;
	private int scoreP2;
	private int currentPlayer;
	private Tile previewTile;
	private String feedback;
	private boolean gameOver;
	private PropertyChangeSupport pcs;

	/**
	 * Our constructor for our game, with all attributes declared.
	 * 
	 * @param size the size of however big the user sets the grid
	 */
	public GameModel(int size) {
		// setSize(3);? or different method for making initial grid

		this.pcs = new PropertyChangeSupport(this);
		this.size = size;
		this.currentPlayer = 1;
		this.feedback = "";
		this.gameOver = false;
		this.board = new Tile[size][size];

		// This generates a new previewTile at the start of the game
		generateNewPreview();
	}

	private void generateNewPreview() {

	}

	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	public void removePropertyChangeListener(PropertyChangeListener listener) {
		pcs.removePropertyChangeListener(listener);
	}

	public void setSize(int newSize) {
		// probably need some loop to make size of grid
		if (size <= 0)
			throw new IllegalArgumentException("Size must be positive");

		this.size = newSize;
		this.board = new Tile[size][size];

		pcs.firePropertyChange("boardReset", null, null);
	}

	public Tile[][] getBoard() {
		return board;
	}

	public void setTile(int row, int col, Tile tile) {
		// make sure tile isnt out of bounds?

		Tile old = board[row][col];
		board[row][col] = tile;

		// went off of my tictactoe
		// pcs.firePropertyChange("cell", old, expected);
		pcs.firePropertyChange("boardUpdate", old, tile);
	}

	public Tile getPreviewTile() {
		return previewTile;
	}

	public void rotatePreviewTile() {
		// do we need to add something if a new tile is in the
		// preview tile slot
		previewTile.rotateClockwise();
		// something like this property change?
		// pcs.firePropertyChange("previewRotate", old/null, previewTile);
	}

	public int getScoreP1() {
		return scoreP1;
	}

	public int getScoreP2() {
		return scoreP2;
	}

	// TODO:
	// Update the logic, check ifBoardFull Method
	// Loop through entire size of the grid
	// we need to create a variable
	// increment said variable by one
	// we will check every time we can increment
	// when we set our size example: 3xe3, Size of 9
	// we will work our way up to the set size (squared)
	public boolean isGameOver() {

		return gameOver;
	}

	public int getCurrentPlayer() {
		return currentPlayer;
	}

	public void switchPlayer() {
		int oldPlayer = currentPlayer;

		if (currentPlayer == 1) {
			currentPlayer = 2;
		} else {
			currentPlayer = 1;
		}

		// pcs.firePropertyChange("playerSwitch",...,...);
	}

	public boolean isLegalMove(int row, int col) {
		return true;
	}

	public void placeTile(int row, int col) {
		if (!isLegalMove(row, col)) {
			updateFeedback("Illegal move!");
			return;
		}
		Tile newTile = new Tile();
		newTile.setOwner(currentPlayer);

		setTile(row, col, newTile);
		cascade(row, col);
		// do we switch the player here?
	}

	public void cascade(int startRow, int startCol) {
		// enter cascade code
		pcs.firePropertyChange("cascade", null, null);
	}

	public String getFeedback() {
		return feedback;
	}

	public void updateFeedback(String msg) {
		String old = this.feedback;
		this.feedback = msg;
		// pcs.firePropertyChange("feedback",...,...);
	}

	public int getSize() {
		return size;
	}

	public void clearGame() {
		// components to a clear game
		// reset scores
		// game is reset to beginning
		// start with the red person
		// feedback gets reset to beginning state
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				board[r][c] = new Tile();
			}
		}

		previewTile = new Tile();

		// pcs.firePropertyChange("gameClear",...,...);
	}
}