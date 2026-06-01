package mvcSquares;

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
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SquareView extends Application implements PropertyChangeListener, EventHandler<ActionEvent> {

	/**
	 * Should spawn a blank window to verify that JavaFX is working
	 */

	private SquareModel model;
	/* Makes a comboBox for the size of whatever they desire */
	private ComboBox<String> sizesCB;

	private Label feedbackLabel;
	/* will allow for clearing the grid */
	private Button clear;
	/* allows to check the current size of the grid */
	private int currentViewSize;

	private GridPane gridPane;

	@Override
	public void start(Stage primaryStage) {
		try {
			/* Instantiates the MyModel object */
			this.model = new MagicSquareModel(3);
			this.currentViewSize = model.getSize();
			// registers property changeListener
			model.addPropertyChangeListener(this);

			// good choice for root node
			BorderPane root = new BorderPane();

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

			this.feedbackLabel = new Label(model.getFeedback());

			topBox.getChildren().addAll(feedbackLabel);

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

			// Label for the feedback area

//			GridPane gp = new GridPane();
//			for (int row = 0; row < 5; row++) {
//				for (int col = 0; col < 5; col++) {
//					gp.add(new Button(row + "c: " + col), col, row);
//				}
//			}
//			root.setRight(gp);

//			TabPane tp = new TabPane();// The container to hold all our tabs
//
//			Tab gridTab = new Tab("Grid", gp);
//			tp.getTabs().add(gridTab);

			Scene scene = new Scene(root, 400, 400);
			primaryStage.setScene(scene);
			// sets title to whatever text is given to the return
			primaryStage.setTitle(model.getTitle());

//			root.setCenter(tp);
			primaryStage.show();

		} catch (Exception e) {
			e.printStackTrace();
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
// lambda functions replace ActionEvent
//	public void handle(ActionEvent event) {
//		String text = "";
////		if (event.getSource() == sizesCB) {
////			squareModel.setSize(3);
////		}
////		outputL.setText(text);
////	}
//		if (sizesCB.getSelectionModel().getSelectedItem() == "1") {
//			model.setSize(3);
//		}
//		if (sizesCB.getSelectionModel().getSelectedItem() == "3") {
//			model.setSize(5);
//		}
//		if (sizesCB.getSelectionModel().getSelectedItem() == "5") {
//			model.setSize(3);
//		}
//		outputL.setText(text);
//	}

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

			// 4. Update the feedback
			model.getFeedback();

		} else if ("cell".equals(propertyName) || "clear".equals(propertyName)) {
			// A cell changed or the board was cleared.
			// We need to update the text in the grid and the feedback.

			// A simple way is to just rebuild the grid.
			// (A more efficient way would be to update just the
			// text fields, but this is fine).
			buildGrid();
			model.getFeedback();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
	// lambda functions replace ActionEvent

	@Override
	public void handle(ActionEvent arg0) {

	}

}
