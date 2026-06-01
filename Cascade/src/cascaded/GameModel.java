package cascaded;

import java.beans.*;
import java.util.LinkedList;
import java.util.Queue;
import cascaded.Tile;

/**
 * Represents the full state of the Cascade game. Stores the board, scores,
 * current player, and handles tile placement and cascading.
 */
public class GameModel {
	/** Grid that holds all the tiles on the board */

	private Tile[][] board;

	/** The width/height of the square board. */
	private int size;

	/** Score for Player 1. */
	private int scoreP1;

	/** Score for Player 2. */
	private int scoreP2;

	/** Tracks whose turn it is (1 or 2). */
	private int currentPlayer;

	/** The next tile that the current player will place. */
	private Tile previewTile;

	/** Message describing game status or actions. */
	private String feedback;

	/** number of tiles present on the board placed */
	private int placedCount;

	/* notifies the view when the model changes */
	private PropertyChangeSupport pcs;

	/* Our lookup Table: up = (-1,0). right = (0,1). down = (1,0). left= (0,1) */
	private static final int[][] lookupTab = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };

	/**
	 * creates a model with a board of the size given
	 * 
	 * @param size the height and width of the square board( size x size)
	 */
	public GameModel(int size) {
		// demonstration to see if cascade works

		pcs = new PropertyChangeSupport(this);
		this.currentPlayer = 1;
		this.feedback = "";
		this.placedCount = 0;
		this.board = new Tile[size][size];
		this.size = size;
		generateNewPreview();
	}

	/**
	 * Creates a new preview tile for the current player. Notifies listeners that
	 * the preview has changed.
	 */
	private void generateNewPreview() {
		this.previewTile = new Tile();
		this.previewTile.setOwner(this.currentPlayer);
		pcs.firePropertyChange("previewChanged", null, null);
	}

	/**
	 * when the model updates a listener is added
	 * 
	 * @param listener the listener to add
	 */
	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	/*
	 * checks if the size is greater than 0 to be legal and then sets it and clears
	 * the board guaranteeing it's fresh.
	 * 
	 * @param newSize the new board size
	 */
	public void setSize(int newSize) {
		if (newSize <= 0) {
			throw new IllegalArgumentException("Size has to be positive");
		}
		this.size = newSize;
		// calls our clear Game to make sure board is brand new slate
		clearGame();
	}

	/**
	 * sets the board to be a newBoard
	 * 
	 * @param newBoard a 2D array of tiles
	 */
	public void setBoard(Tile[][] newBoard) {

		this.board = newBoard;
		pcs.firePropertyChange("boardReset", null, board);
	}

	/**
	 * 
	 * Returns the full tile grid.
	 *
	 * @return the board as a 2D Tile array
	 */
	public Tile[][] getBoard() {
		return board;
	}

	/**
	 * Gets the tile at the given row and column.
	 *
	 * @param row the row index
	 * @param col the column index
	 * @return the tile at the specific position, or if out of bounds; null
	 */
	public Tile getTile(int row, int col) {
		if (row < 0 || row >= size || col < 0 || col >= size)
			return null;
		return board[row][col];

	}

	/**
	 * Places a tile at the given position and notifies listeners.
	 *
	 * @param row  the row index
	 * @param col  the column index
	 * @param tile the tile to place
	 */
	public void setTile(int row, int col, Tile tile) {
		Tile old = board[row][col];
		board[row][col] = tile;

		pcs.firePropertyChange("boardUpdated", old, tile);
	}

	/**
	 * Attempts to place the preview tile at the given board location. Handles
	 * cascading, score updates, and switching players.
	 *
	 * @param row the row index
	 * @param col the column index
	 */
	public void placeTile(int row, int col) {
		if (!isLegalMove(row, col))
			return;
		Tile tileToPlace = this.previewTile;
		setTile(row, col, tileToPlace);
		placedCount++;
		// switched order of tile cascading then boardUpdating
		cascade(row, col);
		updateScores();
		pcs.firePropertyChange("boardUpdated", null, null);
		// checks if gameIsOver and whatCases they result in
		if (isGameOver()) {
			// determines the winner and explicitly handling ties to avoid defaulting to
			// Player 2
			String msg;
			if (scoreP1 > scoreP2) {
				msg = "Player 1 Wins!";
			} else if (scoreP2 > scoreP1) {
				msg = "Player 2 Wins!";

			} else {
				msg = "It's a draw. Both players have " + scoreP1;
			}
			pcs.firePropertyChange("gameOver", null, msg);
		} else {

			switchPlayer();
			generateNewPreview();
		}

	}

	/**
	 * Returns the tile the player will place next.
	 *
	 * @return the preview tile
	 */
	public Tile getPreviewTile() {
		return previewTile;
	}

	/**
	 * Returns the board size.
	 *
	 * @return the board dimension
	 */
	public int getSize() {
		return size;
	}

	/**
	 * Rotates the preview tile clockwise and notifies the view.
	 */
	public void rotatePreviewTile() {
		// if Game is over Prevent User from rotating
		if (isGameOver()) {
			return;
		}
		if (previewTile != null) {
			previewTile.rotateClockwise();
			pcs.firePropertyChange("previewChanged", null, null);
		}
		// prevents the user from rotating the tile

	}

	/** @return Player 1's score. */
	public int getScoreP1() {
		return scoreP1;
	}

	/** @return Player 2's score. */
	public int getScoreP2() {
		return scoreP2;
	}

	/**
	 * Checks if the board is full.
	 *
	 * @return true if all spaces are filled
	 */
	public boolean isGameOver() {
		return placedCount == size * size;
	}

	/**
	 * Returns the player whose turn it is.
	 *
	 * @return 1 or 2
	 */
	public int getCurrentPlayer() {
		return currentPlayer;
	}

	/**
	 * Switches the turn from one player to the other. Notifies listeners that the
	 * turn has changed.
	 */
	public void switchPlayer() {
		 
		if (currentPlayer == 1) {
			currentPlayer = 2;
		} else {
			currentPlayer = 1;
		}

		pcs.firePropertyChange("turnChanged", null, currentPlayer);
	}

	/**
	 * Checks if a move is within board bounds and the space is empty.
	 *
	 * @param row the row index
	 * @param col the column index
	 * @return true if the move is allowed
	 */
	public boolean isLegalMove(int row, int col) {
		if (!inBounds(row, col))
			return false;
		if (board[row][col] != null)
			return false;
		return true;
	}

	/**
	 * Counts ownership of all tiles on the board and updates both player scores.
	 * Notifies listeners when the scores change.
	 */
	public void updateScores() {
		int p1 = 0;
		int p2 = 0;

		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				Tile t = board[r][c];
				if (t == null)
					continue;

				if (t.getOwner() == 1)
					p1++;
				if (t.getOwner() == 2)
					p2++;
			}
		}

		scoreP1 = p1;
		scoreP2 = p2;

		pcs.firePropertyChange("scoreUpdate", null, new int[] { p1, p2 });
	}

	/**
	 * Helper method to check if the given row and column are inside the board.
	 *
	 * @return true if inside the board
	 */
	private boolean inBounds(int r, int c) {
		return r >= 0 && r < size && c >= 0 && c < size;
	}

	/**
	 * Performs the cascading capture process starting from a placed tile. Uses a
	 * queue to process tiles that have changed ownership.
	 *
	 * @param startRow the row of the newly placed tile
	 * @param startCol the column of the newly placed tile
	 */
	public void cascade(int startRow, int startCol) {
		// Queue for the tiles on who they will attack next
		Queue<int[]> queue = new LinkedList<>();

		// Add the starting tile to the queue
		queue.add(new int[] { startRow, startCol });

		// Begin cascade loop, don't stop while queue has things inside of it
		while (!queue.isEmpty()) {

			// Remove the tile currently attacking
			// poll retrieves the head of queue
			int[] currentAttacker = queue.poll();

			// Take the attacker tile’s coordinates array.
			// Store the row[0] in variable r.
			// Store the column[1] in variable c
			int r = currentAttacker[0];
			int c = currentAttacker[1];

			// Go to coordinates r and c
			// get that tile from the board, label it attacker
			Tile attacker = board[r][c];
			// Safety: if its a empty square somehow, skip
			if (attacker == null)
				continue;
			// Get attacker’s arrows array (boolean[4])
			boolean[] arrows = attacker.getArrows();

			// Loop through all 4 directions
			for (int d = 0; d < 4; d++) {
				// If attacker has no arrow in this direction, skip
				if (!arrows[d]) {
					continue;
				}
				// Compute the neighbors Row
				int neighborRow = r + lookupTab[d][0];
				// Compute the neighbor’s column
				int neighborCol = c + lookupTab[d][1];

				// If neighbor is out of bounds, skip
				// if (neighborRow < 0 || neighborRow >= size || neighborCol < 0 || neighborCol
				// >= size)
				if (!inBounds(neighborRow, neighborCol)) {
					continue;
				}
				// Take the neighborRow, and neighborCol and find defender Tile
				Tile defender = board[neighborRow][neighborCol];
				// If no defender present, skip
				if (defender == null)
					continue;

				// Identify the defender's arrows array
				boolean[] defArrows = defender.getArrows();

				// Compute opposite direction so up looks at down arrow 0→2
				// and left looks at right arrow 1→3 (or vice versa)
				int opposite = (d + 2) % 4;
				// determines if it should capture or not dependent on the present cases.
				boolean shouldCapture = false;

				// prevents infinite loops where two tiles keep capturing each other
				// stops if we already own this tile
				if (defender.getOwner() == attacker.getOwner())
					continue;
				if (!defArrows[opposite]) {
					// if it has nothing pointing back at it will go to capture logic below
					shouldCapture = true;

				} else { // If defender has an arrow pointing back
					if (attacker.getValue() > defender.getValue())
						// defender.setOwner(attacker.getOwner());
						shouldCapture = true;
				}
				// This will check the boolean to see if it can implement the logic for
				if (shouldCapture) {
					// flip defender to the same color
					defender.setOwner(attacker.getOwner());
					// adds to queue of current attacker to be used next
					queue.add(new int[] { neighborRow, neighborCol });
				}
			}
		}
	}

	/**
	 * Returns a combined feedback message including current scores.
	 *
	 * @return feedback string
	 */
	public String getFeedback() {
		return feedback + " | P1 Score: " + scoreP1 + " | P2 Score: " + scoreP2;
	}

	/**
	 * Updates the feedback message and notifies listeners.
	 *
	 * @param msg the new message
	 */
	public void setFeedback(String msg) {
		String old = this.feedback;
		this.feedback = msg;
		pcs.firePropertyChange("feedback", old, msg);
	}

	/**
	 * rotates the previewTile CCW
	 */

	public void rotatePreviewTileCCW() {
		// if Game is over Prevent User from rotating
		if (isGameOver()) {
			return;
		}
		if (previewTile != null) {
			// This calls the method written in the tile Class
			previewTile.rotateCounterClockwise();
			// fires a propertyChange
			pcs.firePropertyChange("previewChanged", null, null);
		}

	}

	/**
	 * Resets the game board, scores, and preview tile for a new game. Fires a
	 * propertyChange to update the score and initialize it to 0,0
	 */
	public void clearGame() {
		// does what setSize used to and initializes a new board and
		// fires the propertyChange to reset board data
		this.board = new Tile[size][size];
		pcs.firePropertyChange("boardReset", null, null);
		// resets the player score feedback
		currentPlayer = 1;
		scoreP1 = 0;
		scoreP2 = 0;
		placedCount = 0;
		feedback = "";

		generateNewPreview();
		// fixed the arrays to actually clear the game and generate new scores for the
		// player
		pcs.firePropertyChange("scoreUpdate", null, new int[] { 0, 0 });//
		// also to prevent the turn from not updating added the pcs
		pcs.firePropertyChange("turnChanged", null, currentPlayer);
		// ("turnChanged, );
	}

}