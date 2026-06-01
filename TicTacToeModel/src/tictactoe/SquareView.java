package tictactoe;
/**@author 1
 * 
 */
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Stage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SquareView extends Application implements PropertyChangeListener {

	/**
	 * Should spawn a blank window to verify that JavaFX is working
	 */

	private SquareModel model;
	/* Makes a comboBox for the size of whatever they desire */
	private ComboBox<String> sizesCB;

	private Label feedbackLabel;
	/* will allow for clearing the grid */
	private Button clear;
	/* Creates the series of radioButtons */
	/* tic tac toe button */
	private RadioButton tttButton;
	/* Magic Square Button */
	private RadioButton msButton;
	/* Group to toggle between buttons */
	private ToggleGroup modelGroup;

	/* allows to check the current size of the grid */
	private int currentViewSize;

	private GridPane gridPane;

	private Stage mainStage;

	@Override
	public void start(Stage primaryStage) {
		try {
			this.mainStage = primaryStage;
			/* Instantiates the initial model we want to display */
			this.model = new TicTacToeModel(3);

			// Create the series of radio Buttons, and toggle group for the tic-tac-toe
			modelGroup = new ToggleGroup();
			tttButton = new RadioButton("Tic-Tac-Toe");
			tttButton.setToggleGroup(modelGroup);
			tttButton.setUserData("Tic-Tac-Toe"); // stores a model instance

			tttButton.setSelected(true);
			// Create the series of radio Buttons, and toggle group for the tic-tac-toe
			msButton = new RadioButton("Magic-Squares");
			msButton.setToggleGroup(modelGroup);
			msButton.setUserData("MagicSquare"); // stores another model instance

			// add our buttons to layout box
			VBox modelBox = new VBox(10, tttButton, msButton);
			// good choice for root node

			BorderPane root = new BorderPane();
			root.setRight(modelBox); // put them on the right side

			// all this does is call the switchModel method and switches the model if it's
			// not null
			modelGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
				if (newToggle != null) {

					// 1. gets the tag from the button
					String modelType = (String) newToggle.getUserData();

					// 2. get's the size from the comboBox
					String sizeString = sizesCB.getValue();
					// 3. calls helper with both pieces of info
					switchModel(modelType, sizeString);
				}
			});
			// this.model = new TicTacToeModel(3);

			this.currentViewSize = model.getSize();
			// registers property changeListener
			model.addPropertyChangeListener(this);

			// allows values to be added directly to a ComboBox
			sizesCB = new ComboBox<>();
			sizesCB.getItems().addAll("3", "4", "5", "6", "7", "8", "9");
			sizesCB.setValue(Integer.toString(this.currentViewSize));// set'default square
			// sizesCB.setOnAction(this);
			clear = new Button("Clear");

			HBox topBox = new HBox(10);
			topBox.getChildren().addAll(sizesCB, clear);
			root.setTop(topBox);

			this.gridPane = new GridPane();
			buildGrid();
			root.setCenter(this.gridPane);

			this.feedbackLabel = new Label();
			updateFeedback();
			root.setBottom(feedbackLabel);

			// topBox.getChildren().addAll(feedbackLabel);

			clear.setOnAction(event -> {

				model.clear();
			});
			sizesCB.setOnAction(event -> {
				String selected = sizesCB.getValue();
				try {
					int newSize = Integer.parseInt(selected);
					if (newSize != this.currentViewSize) {
						model.setSize(newSize);
					}
				} catch (NumberFormatException e) {

				}

			});

			Scene scene = new Scene(root, 400, 400);
			primaryStage.setScene(scene);

//
			this.mainStage.setTitle(model.getTitle());
			this.mainStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Manages the model itself switching between removing and updating
	 * 
	 * @param newToggle whichever toggle is toggled(magicSquare or ttt)
	 */
	private void switchModel(String modelType, String sizeString) {

		int newSize;
		try {
			newSize = Integer.parseInt(sizeString);

		} catch (NumberFormatException e) {
			newSize = 3;
		}
		// This removes the previous model iff a model is currently there and not null
		if (this.model != null) {
			this.model.removePropertyChangeListener(this);
		}
		// creates brand new model with correct size
		if (modelType.equals("Tic-Tac-Toe")) {
			this.model = new TicTacToeModel(newSize);
		} else if (modelType.equals("MagicSquare")) {
			this.model = new MagicSquareModel(newSize);
		}

		this.model.addPropertyChangeListener(this);

		updateViewFromModel();
	}

	/**
	 * helper method designed to updateThe view now from the model that's present
	 */
	private void updateViewFromModel() {
		this.model.clear(); // clear the new model's data
		this.currentViewSize = model.getSize(); // Gets its size
		sizesCB.setValue(Integer.toString(this.currentViewSize));
		buildGrid();

		updateFeedback(); // Updates the feedback Label
		this.mainStage.setTitle(model.getTitle()); // updates the windows title
	}

	/**
	 * gets latest feedback from model and updates the feedbackLabel on the screen
	 */
	private void updateFeedback() {
		if (model != null && feedbackLabel != null) {
			feedbackLabel.setText(model.getFeedback());
		}
	}

	public void buildGrid() {
		gridPane.getChildren().clear();
		for (int r = 0; r < this.currentViewSize; r++) {
			for (int c = 0; c < this.currentViewSize; c++) {
				// 1. Create the TextField
				TextField tf = new TextField();

				// 2. Set its text from the model
				tf.setText(model.getValueAt(r, c));

				// 3. Add a listener to send changes TO the model
				// (These are needed so the lambda can use them)
				final int row = r;
				final int col = c;

				tf.textProperty().addListener((obs, oldText, newText) -> {
					// This is the "controller" part!
					model.setValueAt(newText, row, col);
				});

				// 4. Add it to the gridPane
				gridPane.add(tf, c, r); // (col, row)
			}
		}
	}

	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		String propertyName = evt.getPropertyName();

		// Decides what to do based on name
		if ("size".equals(propertyName)) {
			// this means the size changed prompting us to rebuild grid
			this.currentViewSize = model.getSize();

			// 2. Update the ComboBox to match (in case the model
			// changed size for some other reason)
			sizesCB.setValue(Integer.toString(this.currentViewSize));

			// 3. Rebuild the entire grid
			buildGrid();
			updateFeedback();

		} else if ("cell".equals(propertyName) || "clear".equals(propertyName)) {
			// A cell changed or the board was cleared.
			// text needs to be updated in the grid and the feedback.

			// just rebuild the grid.
			buildGrid();
			updateFeedback();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}

}
