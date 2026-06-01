package cascaded;

import java.beans.*;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameView extends Application
		implements PropertyChangeListener { /* makes an instance of the model to be referenced */
	private GameModel model;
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
		// makes a model with size of 5 for board
		model = new GameModel(5);
		model.addPropertyChangeListener(this);

		// Setup Board
		gp = new GridPane();
		gp.setHgap(5);
		gp.setVgap(5);

		// creates the scores and turn labels
		turnLabel = new Label("Player 1(red)");
		scoreLabel = new Label("P1:0 | P2: 0");
		// can't click this button(preview)
		previewButton = new Button();
		previewButton.setPrefSize(80, 80);
		previewButton.setMouseTransparent(true);

		Button rotateBtn = new Button("Rotate ↻");
		rotateBtn.setOnAction(e -> model.rotatePreviewTile());
		// this is the rotate button found here:
		// https://www.hotsymbol.com/symbol/clockwise-open-circle-arrow
		Button rotateCCW = new Button("Rotate ↺");
		rotateCCW.setOnAction(e -> model.rotatePreviewTileCCW());

		// Reset Button
		Button resetBtn = new Button("Restart");
		resetBtn.setOnAction(e -> model.clearGame());
		// creates a comboxBox for the integers
		ComboBox<Integer> sizeBox = new ComboBox<>();
		sizeBox.getItems().addAll(2, 3, 5, 8);
		sizeBox.setValue(5);
		sizeBox.setOnAction(e -> model.setSize(sizeBox.getValue()));
		// This is the VBOX that houses all the preview tile, rotate, score and such
		VBox sidebar = new VBox(20); // 20px vertical spacing between items
		sidebar.setPadding(new Insets(20));
		sidebar.setAlignment(Pos.CENTER);
		sidebar.setStyle("-fx-background-color: #E0E0E0;");

		// Add only the controls we care about
		sidebar.getChildren().addAll(previewButton, turnLabel, scoreLabel, new Label("Next Tile:"), rotateBtn,
				rotateCCW, new Label("Board Size:"), sizeBox, resetBtn);
		sidebar.setPadding(new Insets(20));
		sidebar.setStyle("-fx-background-color: #E0E0E0;");

		// adds the grid pane to the right for the BIG HBox Root and the side bar with
		// everything else to the right
		HBox root = new HBox(20, gp, sidebar);
		root.setPadding(new Insets(20));

		// Initial Build
		buildGrid(); //
		updatePreview(); // Shows the first Red tile

		Scene scene = new Scene(root, 900, 650);
		primaryStage.setTitle("Cascade");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	// DYNAMIC GRID
	private void buildGrid() {
		gp.getChildren().clear();
		// calls size of model
		int size = model.getSize();
		for (int r = 0; r < size; r++) {
			for (int c = 0; c < size; c++) {
				Button btn = new Button();
				btn.setPrefSize(70, 70);

				final int row = r;
				final int col = c;
				// CONNECT CONTROLLER
				btn.setOnAction(e -> model.placeTile(row, col));
				// grid pane adds the button to it
				gp.add(btn, c, r);
			}
		}
	}

	/**
	 * renders a tile's color, initializes it to have nothing it gets the owner,
	 * then gives them a color based off of the owner It also then checks based off
	 * of the array if it will give an up,down,left,or right arrow
	 * 
	 * @param btn a button for the tile to be rendered onto.
	 * @param t   the specific tile that is being rendered.
	 */
	private void renderTile(Button btn, Tile t) {
		if (t == null) {
			btn.setStyle("-fx-background-color: lightgray; -fx-border-color: gray;");
			btn.setText("");
			return;
		}

		// makes the color and border for the tiles, setting the font as well for the
		// number (the button)
		// checks for either each owner and then assigns the color if it's owned or not
		int owner = t.getOwner();
		String color = (owner == 1) ? "#ffcccc" : (owner == 2 ? "#ccccff" : "#ffffff");
		String border = (owner == 1) ? "red" : (owner == 2 ? "blue" : "gray");
		btn.setStyle("-fx-background-color: " + color + "; -fx-border-color: " + border + "; -fx-font-size: 14px;"
				+ "-fx-font-family: 'Courier New';" + "-fx-font-weight: bold;");

		// grabs the boolean of arrows
		// checks what position it is and then if true then show case that symbol
		boolean[] arr = t.getArrows(); // [up,right,down,left]
		String up = (arr.length > 0 && arr[0]) ? "  ^" : " ";
		String right = (arr.length > 1 && arr[1]) ? ">" : " ";
		String down = (arr.length > 2 && arr[2]) ? "  v" : " ";
		String left = (arr.length > 3 && arr[3]) ? "<" : " ";

		String text = up + "\n" + left + " " + t.getValue() + " " + right + "\n" + down;
		btn.setText(text);
	}

	/**
	 * get winner and show and make sure that the preview isn't modified after game
	 * is over
	 */
	private void updatePreview() {
		renderTile(previewButton, model.getPreviewTile());
	}

	/**
	 * updates the board by looping
	 */
	private void updateBoard() {
		// loops through all buttons in the gridPane
		for (Node node : gp.getChildren()) {
			if (node instanceof Button) {
				int r = GridPane.getRowIndex(node);
				int c = GridPane.getColumnIndex(node);
				Tile t = model.getTile(r, c);

				renderTile((Button) node, t);
			}
		}
	}

	/**
	 * this is a controller handling all the propertyChangeEvents
	 */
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
			turnLabel.setText("Player " + p + (p == 1 ? " (red)" : " (blue)"));
		}
		//
		if (evt.getPropertyName().equals("scoreUpdate")) {
			int[] scores = (int[]) evt.getNewValue();
			scoreLabel.setText("P1: " + scores[0] + " | P2: " + scores[1]);
		}
		// this triggers the GameOver popUp
		if (evt.getPropertyName().equals("gameOver")) {
			String winner = (String) evt.getNewValue();
			// ENUM for alert
			new Alert(AlertType.INFORMATION, winner).showAndWait();
		}

	}

	public static void main(String[] args) {
		launch(args);
	}
}