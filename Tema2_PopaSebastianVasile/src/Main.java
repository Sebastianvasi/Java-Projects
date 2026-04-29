package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.view.MainView;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(new MainView().getView(), 900, 600);
        stage.setTitle("Zoo Management - MVVM");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}