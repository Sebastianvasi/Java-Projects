package org.example.view;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;

public class MainView {

    public Parent getView() {
        TabPane tabPane = new TabPane();

        Tab animaleTab = new Tab("Animale");
        animaleTab.setClosable(false);
        animaleTab.setContent(new AnimalView().getView());

        Tab exemplareTab = new Tab("Exemplare");
        exemplareTab.setClosable(false);
        exemplareTab.setContent(new ExemplarView().getView());

        tabPane.getTabs().addAll(animaleTab, exemplareTab);

        Button exitButton = new Button("EXIT");
        exitButton.setOnAction(e -> Platform.exit());

        VBox content = new VBox(10, tabPane, exitButton);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        return scrollPane;
    }
}