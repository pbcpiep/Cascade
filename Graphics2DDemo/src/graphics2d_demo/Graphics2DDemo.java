package graphics2d_demo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Graphics2DDemo extends Application {

	@Override
	public void start(Stage primaryStage) throws Exception {

		BorderPane root = new BorderPane();

		Canvas canvas = new Canvas(500, 500);
		GraphicsContext gc = canvas.getGraphicsContext2D();

		renderPrettyPicture(gc);

		root.setCenter(canvas);

		primaryStage.setTitle("Demonstrating Graphics 2D");
		primaryStage.setScene(new Scene(root, 500, 675));
		primaryStage.show();

	}

	private void renderPrettyPicture(GraphicsContext gc) {
		gc.setStroke(Color.BLUE);
		// We can draw outlines of various shapes
		// this draws an oval centered at (55, 30) 40 pixels wide by 20 pixels tall
		gc.strokeOval(55, 45, 30, 25);
		// can modify to make different shapes
		// read java doc
		// https://docs.oracle.com/javase/8/javafx/api/javafx/scene/canvas/GraphicsContext.html
		// Now change the active color
		gc.setStroke(Color.GREEN);
		gc.setFill(Color.RED);

		gc.fillRect(5, 5, 35, 35);

		gc.translate(50, 50);
		// we can make the button able to be rotated
		gc.rotate(30);

		// just copied this part

		gc.setStroke(Color.GREEN);
		gc.strokeLine(0, 50, 50, 50);// draw a horizontal green line
		gc.translate(-50, -50);

	}

	public static void main(String[] args) {
		launch(args);
	}
}
