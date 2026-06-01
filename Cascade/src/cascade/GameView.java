package cascade;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameView extends Application {

	private GameModel model;
	private Button previewButton;
	private GridPane gp;
	private Label turnLabel;
	

	@Override
	public void start(Stage primaryStage) {
		// 1. The Left Side: 3x3 Grid of Buttons

		// BorderPane root1 = new BorderPane();
		model = new GameModel(5);
		//model.addPropertyChangeListener(this);
		
		gp = new GridPane();
		//sets the heights between the stiles and widths between the tiles
		//gp.setHgap(5); gp.setVgap(5);
		turnLabel = new Label("Player 1(Red)");
		
		previewButton = new Button();
		previewButton.setPrefSize(80, 80);
		previewButton.setMouseTransparent(true);
		// found online and not AI generated https://www.hotsymbol.com/symbol/clockwise-open-circle-arrow
		Button rotateBtn =  new Button("↻");
		//rotateBtn.setOnAction(e -> );
		VBox sideBar = new VBox(20, new Label("Turn:"), turnLabel, new Label("Next:"), previewButton, rotateBtn);
		sideBar.setPadding(new Insets(20));
		//a little CSS to make it gray 
		sideBar.setStyle("-fx-background-color: #E0E0E0;");
		HBox root = new HBox(20, gp, sideBar);
//		for (int row = 0; row < 3; row++) {
//			for (int col = 0; col < 3; col++) {
//				Button tileButton = new Button();
//				tileButton.setPrefSize(100, 100); // Size of each tile
//				gp.add(tileButton, col, row);
//			}
//		}
		private void buildGrid() {
			gp.getChildren().clear();
			int size = model.getSize();
		}

		// 2. The Right Side: VBox for info (Preview, Score, etc.)
		VBox rightSide = new VBox();
		previewButton = new Button();
		previewButton.setPrefSize(80,80);
		previewButton.setMouseTransparent(true);

		
		// Lines below Work just not efficient enough.

		// HBox rotateBox = new HBox();

		// this sets the borderPane
		// creating the previewTile Button
//		rightSide.getChildren().add(new Button());
//		
//		//Creates the rotate VBOX which will house both 
//		rightSide.getChildren().add(new Button());
//		rightSide.setPrefWidth(100);
//		rightSide.setPrefHeight(100);
//		
//		rightSide.getChildren().addAll(rotateBox);
//		for (int i = 0; i < 3; i++) {
//			rightSide.getChildren().add(new Button("VB " + i));
//			
//		}

		rightSide.getChildren().addAll(previewButton);

		rightSide.setPrefWidth(200); // Set a fixed width for the sidebar

		rightSide.setStyle("-fx-background-color: #E0E0E0;"); // Light grey to see it clearly

		// 3. Main Container: HBox to put them side-by-side
		HBox root = new HBox(20); // 20px spacing between Grid and Sidebar
		root.setPadding(new Insets(20)); // Padding around the outside
		root.getChildren().addAll(grid, rightSide);

		
		// Scene Setup
		Scene scene = new Scene(root, 800, 600);
		primaryStage.setTitle("Cascade");
		primaryStage.setScene(scene);
		primaryStage.show();
	
	}

	private void applyStyle(Button b, int owner) {
		b.setStyle(STYLESHEET_CASPIAN);
	}

	private void stylingTest() {
		previewButton.setStyle("-fx-background-color: #ffcccc;" + "-fx-border-color: #cc0000;"
				+ "-fx-border-width: 2px;" + "-fx-font-size: 24px;" + "-fx-font-weight: bold;");
	}

	public static void main(String[] args) {
		launch(args);
	}
}