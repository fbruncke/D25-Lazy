package dk.sea.d25lazy;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));

        Pane root = new Pane();

        Button btnClick = new Button("click me");
        btnClick.setLayoutY(100);
        btnClick.setLayoutX(100);


        //Car ford = new Car();

        Lazy<Car> ford =new Lazy<>(new LazyHandler<Car>() {
            @Override
            public Car getValue() {
                return new Car();
            }
        });


        btnClick.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                System.out.println(ford.getInstance().model);




            }
        });

        root.getChildren().add(btnClick);

        Scene scene = new Scene(root, 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
