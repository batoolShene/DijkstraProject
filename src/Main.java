import java.io.FileInputStream;
import java.util.Arrays;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class Main extends Application {
	static ComboBox<String> sourceCB = new ComboBox<>();
	static ComboBox<String> targetCB = new ComboBox<>();
	Graph graph = new Graph();

	@Override
	public void start(Stage primaryStage) {
		try {
			Label error = new Label();
			error.setVisible(false);
			graph.readFile();
			String[] cityNames = new String[graph.cities.length];
			for (int i = 0; i < graph.cities.length; i++) {
				String cname = graph.cities[i].getName();
				cityNames[i] = cname;
			}
//			for (int i = 0; i < cityNames.length; i++) {
//				System.out.println(cityNames[i]);
//			}
			ObservableList<String> observableList = FXCollections.observableArrayList(cityNames);
			sourceCB.setItems(observableList);
			targetCB.setItems(observableList);

			HBox v00 = new HBox();
			Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
			VBox root = new VBox();
			Image im = new Image(new FileInputStream("C:\\Users\\batoo\\Desktop\\mapp.jpg"));
			ImageView imageView = new ImageView(im);
			Pane pane = new Pane();
			pane.getChildren().add(imageView);
			imageView.setFitWidth(1050);
			imageView.setFitHeight(screenBounds.getHeight());
			Group[] dots = new Group[graph.cities.length];
			for (int i = 0; i < graph.cities.length; i++) {
				Group dot = createDot(graph.cities[i].calculateX(), graph.cities[i].calculateY(),
						graph.cities[i].getName());
				dots[i] = dot;
			}
			pane.getChildren().addAll(dots);

			Button runB = new Button("Run");
			Label pathLabel = new Label("Path:");
			TextArea pathTA = new TextArea();
			pathTA.setEditable(false);
			Label distanceLabel = new Label("Distance:");
			TextField distanceTF = new TextField();
			distanceTF.setEditable(false);
			VBox rightPane = new VBox(10);
			rightPane.getChildren().addAll(error, new Label("Source :"), sourceCB, new Label("Target :"), targetCB,
					runB, pathLabel, pathTA, distanceLabel, distanceTF);
			runB.setOnAction(v -> {
				String fromChoice = sourceCB.getValue();
				String toChoice = targetCB.getValue();
				if (fromChoice == null || toChoice == null) {
					error.setVisible(true);
					error.setText("Choose from and where you want to go");
				} else {
					int sourceIndex = graph.getIndex(fromChoice);
					int destinationIndex = graph.getIndex(toChoice);
					if (sourceIndex == -1 || destinationIndex == -1) {
						error.setVisible(true);
						error.setText("Invalid city selection");
					} else {
						graph.algo.dijkstra(graph.adjacencyMatrix, sourceIndex, destinationIndex, graph.cities);
						pathTA.setText("Path = " + graph.algo.getPath());
						distanceTF.setText("Distance = " + graph.algo.getDistance() + " km");
					}
				}
			});
			rightPane.setAlignment(Pos.CENTER);
			root.setAlignment(Pos.CENTER);
			root.setSpacing(15);
			v00.getChildren().addAll(pane, rightPane);

			Scene scene = new Scene(v00, screenBounds.getWidth(), screenBounds.getHeight());
			primaryStage.setTitle("World Map");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private Group createDot(double x, double y, String cityName) {
		Circle dot = new Circle(x, y, 5, Color.RED);
		Text cityNameText = new Text(x, y - 10, cityName);
		cityNameText.setFill(Color.BLACK);

		dot.setOnMouseClicked(event -> {
			System.out.println("Dot clicked at: (" + x + ", " + y + ") " + "name : " + cityName);
			if (sourceCB.getValue() == null)
				sourceCB.setValue(cityName);
			else if (targetCB.getValue() == null)
				targetCB.setValue(cityName);
			else {
				sourceCB.setValue(cityName);
				targetCB.setValue(null);
			}
		});

		Group group = new Group();
		group.getChildren().addAll(dot, cityNameText);

		return group;
	}

	public static void main(String[] args) {
		launch(args);
	}
}
