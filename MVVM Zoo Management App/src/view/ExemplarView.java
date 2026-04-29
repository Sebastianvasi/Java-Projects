package org.example.view;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.util.converter.NumberStringConverter;
import org.example.viewmodel.ExemplarItemVM;
import org.example.viewmodel.ExemplarVM;

public class ExemplarView {

    private final ExemplarVM vm = new ExemplarVM();

    public Parent getView() {

        TextField txtExemplarID = new TextField();
        txtExemplarID.setEditable(false);

        TextField txtAnimalID = new TextField();
        TextField txtImagine = new TextField();
        TextField txtLocatie = new TextField();
        TextField txtVarsta = new TextField();
        TextField txtGreutate = new TextField();
        TextField txtSearchSpecie = new TextField();

        Label lblMessage = new Label();

        txtExemplarID.textProperty().bindBidirectional(vm.exemplarIDProperty(), new NumberStringConverter());
        txtAnimalID.textProperty().bindBidirectional(vm.animalIDProperty(), new NumberStringConverter());
        txtImagine.textProperty().bindBidirectional(vm.imagineProperty());
        txtLocatie.textProperty().bindBidirectional(vm.locatieProperty());
        txtVarsta.textProperty().bindBidirectional(vm.varstaProperty(), new NumberStringConverter());
        txtGreutate.textProperty().bindBidirectional(vm.greutateProperty(), new NumberStringConverter());
        txtSearchSpecie.textProperty().bindBidirectional(vm.searchSpecieProperty());

        lblMessage.textProperty().bind(vm.messageProperty());

        TableView<ExemplarItemVM> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(250);

        TableColumn<ExemplarItemVM, Number> c1 = new TableColumn<>("Exemplar ID");
        c1.setCellValueFactory(data -> data.getValue().exemplarIDProperty());

        TableColumn<ExemplarItemVM, Number> c2 = new TableColumn<>("Animal ID");
        c2.setCellValueFactory(data -> data.getValue().animalIDProperty());

        TableColumn<ExemplarItemVM, String> c3 = new TableColumn<>("Imagine");
        c3.setCellValueFactory(data -> data.getValue().imagineProperty());

        TableColumn<ExemplarItemVM, String> c4 = new TableColumn<>("Locație");
        c4.setCellValueFactory(data -> data.getValue().locatieProperty());

        TableColumn<ExemplarItemVM, Number> c5 = new TableColumn<>("Vârstă");
        c5.setCellValueFactory(data -> data.getValue().varstaProperty());

        TableColumn<ExemplarItemVM, Number> c6 = new TableColumn<>("Greutate");
        c6.setCellValueFactory(data -> data.getValue().greutateProperty());

        table.getColumns().addAll(c1, c2, c3, c4, c5, c6);
        table.setItems(vm.getExemplare());

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> vm.selectedExemplarProperty().set(newVal)
        );

        ImageView imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(220);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
        imageView.imageProperty().bind(vm.selectedImageProperty());

        Button add = new Button("ADD");
        Button update = new Button("UPDATE");
        Button delete = new Button("DELETE");
        Button viewAll = new Button("VIEW ALL");
        Button search = new Button("SEARCH");
        Button clear = new Button("CLEAR");

        add.setOnAction(e -> vm.addExemplar());
        update.setOnAction(e -> vm.updateExemplar());
        delete.setOnAction(e -> vm.deleteExemplar());
        viewAll.setOnAction(e -> vm.refreshExemplare());
        search.setOnAction(e -> vm.searchBySpecie());
        clear.setOnAction(e -> vm.clearForm());

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.addRow(0, new Label("Exemplar selectat ID:"), txtExemplarID);
        form.addRow(1, new Label("Animal ID:"), txtAnimalID);
        form.addRow(2, new Label("Imagine path:"), txtImagine);
        form.addRow(3, new Label("Locație:"), txtLocatie);
        form.addRow(4, new Label("Vârstă:"), txtVarsta);
        form.addRow(5, new Label("Greutate:"), txtGreutate);

        HBox buttons = new HBox(10, add, update, delete, viewAll, clear);
        HBox searchBox = new HBox(10, new Label("Specie:"), txtSearchSpecie, search);

        VBox left = new VBox(12,
                new Label("Exemplare"),
                form,
                buttons,
                new Separator(),
                searchBox,
                new Label("Mesaj:"),
                lblMessage,
                new Label("Imagine exemplar selectat:"),
                imageView
        );

        HBox root = new HBox(20, left, table);
        root.setPadding(new Insets(15));
        HBox.setHgrow(table, Priority.ALWAYS);

        return root;
    }
}