package cascade;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import cascade.Tile;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class GameView2 extends Application implements PropertyChangeListener {

	/* makes an instance of the model to be referenced */
	private GameModel2 model;
	/* creates our grid pane to be acted upon */
	private GridPane gp;
	/* creates our preview button/tile */
	private Button previewButton;
	/* makes a label for whoever's turn it is */
	private Label turnLabel;
	/* makes a label for the scores */
	private Label scoreLabel;

	@Override
	public void start(Stage primaryStage) {
		// Initialize Model with a default size (e.g., 5)
		model = new GameModel2(5);
		model.addPropertyChangeListener(this);

		// Setup's Board
		gp = new GridPane();
		// put gaps between tiles/ grid spaces
		gp.setHgap(5);
		gp.setVgap(5);

		// creates the scores and turn labels
		turnLabel = new Label("Player 1 (Red)");
		scoreLabel = new Label("P1: 0 | P2: 0");
		// The Preview is a BUTTON that you can't click
		previewButton = new Button();
		previewButton.setPrefSize(80, 80);
		// turns the button into a ghost and makes any clicks just unavailable
		previewButton.setMouseTransparent(true);

		// this is the rotate button found here:
		// https://www.hotsymbol.com/symbol/clockwise-open-circle-arrow
		Button rotateCW = new Button("Rotate ↻");
		rotateCW.setOnAction(e -> model.rotatePreviewTile());

		// TODO: get them potentially side by side if able
		Button rotateCCW = new Button("Rotate ↺");
		rotateCCW.setOnAction(e -> model.rotatePreviewTileCCW());
		// Reset Button
		// TODO: will actually reset the scores when the reset button is hit
		// instead of only after hitting the screen
		Button resetBtn = new Button("Restart");
		resetBtn.setOnAction(e -> model.clearGame());
		// creates a comboxBox for the integers
		ComboBox<Integer> sizeBox = new ComboBox<>();
		// TODO: get the sizes to actually correspond correctly and not just be
		// arbitrarily there.
		sizeBox.getItems().addAll(3, 5, 8);
		sizeBox.setValue(5);
		sizeBox.setOnAction(e -> model.setSize(sizeBox.getValue()));

		// This is the VBOX that houses all the preview tile, rotate, score and such
		VBox sidebar = new VBox(20); // 20px vertical spacing between items
		sidebar.setPadding(new Insets(20));
		sidebar.setAlignment(Pos.CENTER);
		sidebar.setStyle("-fx-background-color: #E0E0E0;");

		// Add only the controls we care about
		sidebar.getChildren().addAll(previewButton, turnLabel, scoreLabel, new Label("Next Tile:"), rotateCW, rotateCCW,
				new Label("Board Size:"), sizeBox, resetBtn);
		sidebar.setPadding(new Insets(20));
		sidebar.setStyle("-fx-background-color: #E0E0E0;");

		// adds the grid pane to the right for the BIG HBox Root and the sidebar with
		// everything else to the right
		HBox root = new HBox(20, gp, sidebar);
		// gives it wiggle room
		root.setPadding(new Insets(20));

		// Initial Build
		// Builds the buttons based on size 5
		buildGrid();
		// Shows the first Red tile
		updatePreview();
		// TODO also get the resizing for the grid to be correct

		Scene scene = new Scene(root, 900, 650);
		primaryStage.setTitle("Cascade");
		primaryStage.setScene(scene);
		primaryStage.show();

	}

	// DYNAMIC GRID
	private void buildGrid() {
		gp.getChildren().clear();
		// place holder size

		// gets the size from the model
		int size = model.getSize(); // Uses the variable 5
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				Button btn = new Button();
				btn.setPrefSize(70, 70);

				final int row = r;
				final int col = c;
				// CONNECT CONTROLLER
				btn.setOnAction(e -> model.placeTile(row, col));

				gp.add(btn, c, r);
			}
		}
	}

	// COLORS & TEXT
	private void renderTile(Button btn, Tile t) {
		// if the tile is null then it sets the background color to gray and text to
		// nothing
		if (t == null) {
			btn.setStyle("-fx-background-color: lightgray; -fx-border-color: gray;");
			btn.setText("");
			return;
		}

		// Color Logic
		// gives the red or blue depending on if the owner is the first player or not
		String color = (t.getOwner() == 1) ? "#ffcccc" : "#ccccff"; // Red vs Blue tint
		// gives the border for the color as well depending on the first player
		String border = (t.getOwner() == 1) ? "red" : "blue";
		btn.setStyle("-fx-background-color: " + color + "; -fx-border-color: " + border + "; -fx-font-size: 14px;");

		// Arrow Logic (Using the Tile helpers!)
		// will check if tile has a specific arrow, if not
		// allows for multiple arrows and will combine
		// TODO: fix how the arrows look as they are wonky right now
		String text = (t.hasUp() ? "^" : " ") + "\n" + (t.hasLeft() ? "<" : " ") + " " + t.getValue() + " "
				+ (t.hasRight() ? ">" : " ") + "\n" + (t.hasDown() ? "v" : " ");
		// then sets the
		btn.setText(text);
	}
	// TODO: get winner and show and make sure that the preview isn't modified after
	// game is over

	private void updatePreview() {
		renderTile(previewButton, model.getPreviewTile());
	}

	/**
	 * updates the board by looping
	 */
	private void updateBoard() {
		// loops through all buttons in the grid-pane
		for (Node node : gp.getChildren()) {
			if (node instanceof Button) {
				int r = GridPane.getRowIndex(node);
				int c = GridPane.getColumnIndex(node);
				Tile t = model.getTile(r, c);
				renderTile((Button) node, t);
			}
		}
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		if (evt.getPropertyName().equals("boardUpdated"))
			updateBoard();
		if (evt.getPropertyName().equals("previewChanged"))
			updatePreview();
		if (evt.getPropertyName().equals("boardReset")) {
			buildGrid(); // Handle size changes
			updateBoard();
		}
		if (evt.getPropertyName().equals("turnChanged")) {
			int p = (int) evt.getNewValue();
			// ternary operator checks what the new player is and then
			turnLabel.setText("Player " + p + (p == 1 ? " (Red)" : " (Blue)"));
		}
		if (evt.getPropertyName().equals("scoreUpdate")) {
			int[] scores = (int[]) evt.getNewValue();
			scoreLabel.setText("P1: " + scores[0] + " | P2: " + scores[1]);
		}
		if (evt.getPropertyName().equals("gameOver")) {
			String winner = (String) evt.getNewValue();
			// ENUM for alert
			// Inside your propertyChange method:
			new Alert(AlertType.INFORMATION, winner).showAndWait();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}