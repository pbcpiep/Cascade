package cascade;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.LinkedList;
import java.util.Queue;

import cascaded.Tile;

public class GameModel2 implements Cloneable {
//TODO: 
	private Tile[][] board;
	private int size;
	private int scoreP1;
	private int scoreP2;
	private int currentPlayer;
	private Tile previewTile;
	private String feedback;
	private int placedCount;
	private PropertyChangeSupport pcs;
	/* Our lookup Table */
	private static final int[][] lookupTabs = { { -1, 0 }, // UP
			{ 0, 1 }, // Right
			{ 0, -1 }, // Left
			{ 1, 0 }, // DOWN
	};

	// Defaulting the methods to be private instead of public
	// returning a tile class
	public GameModel2(int size) {
		pcs = new PropertyChangeSupport(this);
		this.currentPlayer = 1;
		this.feedback = "";
		this.placedCount = 0;
		this.board = new Tile[size][size];
		this.size = size;
		generateNewPreview();
	}

	private void generateNewPreview() {
		this.previewTile = new Tile();
		this.previewTile.setOwner(this.currentPlayer);
		pcs.firePropertyChange("previewChanged", null, null);
	}

	public void addPropertyChangeListener(PropertyChangeListener listener) {
		pcs.addPropertyChangeListener(listener);
	}

	public void setSize(int newSize) {
		// probably need some loop to make size of grid
		if (newSize <= 0)
			throw new IllegalArgumentException("Size must be positive");

		this.size = newSize;
		this.board = new Tile[size][size];

		pcs.firePropertyChange("boardReset", null, null);
	}

	public void setBoard(Tile[][] newBoard) {
		this.board = newBoard;
		pcs.firePropertyChange("boardReset", null, board);
	}
	// TODO: Lookup table
	// use the clone that
	// since i'm the back-end should not be handing over unrestricted
	// make sure for cascade that we
	// try to make it virtually for the cascade
	// re-think arrows
	// for the lookup table
	// TODO: get re
	// you give me a direction and we tell you who is your neighbor and which arrow
	// to care o=about
	// call the method 4 times instead of having 4 separate methods
	// bugs will hide out
	// TODO: get

	@Override

	protected Object clone() throws CloneNotSupportedException {

		return super.clone();

	}
	//Practice getBoard  Method
//	public Tile[][] getBoard(Tile[][] tile) {
//		return tile.clone();
//	}
	public Tile getTile(int row, int col) {
		if (row < 0 || row >= size || col < 0 || col >= size)
			return null;
		return board[row][col];
	}

	public void setTile(int row, int col, Tile tile) {
		Tile old = board[row][col];
		board[row][col] = tile;

		pcs.firePropertyChange("boardUpdate", old, tile);
	}

	public void placeTile(int row, int col) {
		if (!isLegalMove(row, col))
			return;
		Tile tileToPlace = this.previewTile;

		setTile(row, col, tileToPlace);

		placedCount++;
		cascade(row, col);
		updateScores();

		if (isGameOver()) {
		} else {
			switchPlayer();
			generateNewPreview();
		}
	}

	public Tile getPreviewTile() {
		return previewTile;
	}

	public int getSize() {
		return size;
	}

	public void rotatePreviewTile() {
		if (previewTile != null) {
			previewTile.rotateClockwise();
			pcs.firePropertyChange("previewChanged", null, null);
		}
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
	// when we set our size Example: 3xe3, Size of 9
	// we will work our way up to the set size (squared)
	public boolean isGameOver() {
		return placedCount == size * size;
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

		pcs.firePropertyChange("turnChanged", null, currentPlayer);
	}

	public boolean isLegalMove(int row, int col) {
		// First checks if it's within the bounds and if not returns false
		if (!inBounds(row, col)) {
			return false;

		}
		return true;
	}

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

	private boolean inBounds(int r, int c) {
		return r >= 0 && r < size && c >= 0 && c < size;
	}

	public void cascade(int startRow, int startCol) {
		// notify that cascade has started
		pcs.firePropertyChange("cascade", null, null);

		// Queue holds attacker tiles
		Queue<int[]> queue = new LinkedList<>();
		boolean[][] visited = new boolean[size][size];

		// Enqueue the initial placed tile
		queue.add(new int[] { startRow, startCol });
		visited[startRow][startCol] = true;

		while (!queue.isEmpty()) {
			int[] current = queue.poll();
			// TODO: add logic here later for the actual cascading this will just allow for
			// you to place it for the time-being
			for(int i=0; i<lookupTabs.length; i++) {
				int dirRow = lookupTabs[0][0]; // fetches
				int dirCol = lookupTabs[0][1]; // fetches a 1	
				
			}
				
	}
	}

	// TODO: We need to do a lot
	// Implement the isGameOver
	// score gets updated
	public String getFeedback() {
		return feedback + " | P1 Score: " + scoreP1 + " | P2 Score: " + scoreP2;
	}

	public void setFeedback(String msg) {
		String old = this.feedback;
		this.feedback = msg;
		pcs.firePropertyChange("feedback", old, msg);
	}

	

	public void clearGame() {
		setSize(size);
		currentPlayer = 1;
		scoreP1 = 0;
		scoreP2 = 0;
		placedCount = 0;
		feedback = "";

		generateNewPreview();
		pcs.firePropertyChange("gameCleared", null, null);
	}

}
