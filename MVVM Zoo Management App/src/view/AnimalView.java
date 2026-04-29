package org.example.view;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.NumberStringConverter;
import org.example.viewmodel.AnimalItemVM;
import org.example.viewmodel.AnimalVM;

public class AnimalView {

    private final AnimalVM vm = new AnimalVM();

    public Parent getView() {

        TextField txtId = new TextField();
        txtId.setEditable(false);

        TextField txtCategorie = new TextField();
        TextField txtSpecie = new TextField();
        TextField txtAlimentatie = new TextField();
        TextField txtHabitat = new TextField();
        TextField txtVarsta = new TextField();

        TextField txtFilterSpecie = new TextField();
        TextField txtFilterAlimentatie = new TextField();
        TextField txtFilterHabitat = new TextField();

        txtId.textProperty().bindBidirectional(vm.animalIDProperty(), new NumberStringConverter());
        txtCategorie.textProperty().bindBidirectional(vm.categorieProperty());
        txtSpecie.textProperty().bindBidirectional(vm.specieProperty());
        txtAlimentatie.textProperty().bindBidirectional(vm.alimentatieProperty());
        txtHabitat.textProperty().bindBidirectional(vm.habitatProperty());
        txtVarsta.textProperty().bindBidirectional(vm.varstaMedieProperty(), new NumberStringConverter());

        txtFilterSpecie.textProperty().bindBidirectional(vm.filterSpecieProperty());
        txtFilterAlimentatie.textProperty().bindBidirectional(vm.filterAlimentatieProperty());
        txtFilterHabitat.textProperty().bindBidirectional(vm.filterHabitatProperty());

        TableView<AnimalItemVM> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<AnimalItemVM, Number> c1 = new TableColumn<>("ID");
        c1.setCellValueFactory(data -> data.getValue().animalIDProperty());

        TableColumn<AnimalItemVM, String> c2 = new TableColumn<>("Categorie");
        c2.setCellValueFactory(data -> data.getValue().categorieProperty());

        TableColumn<AnimalItemVM, String> c3 = new TableColumn<>("Specie");
        c3.setCellValueFactory(data -> data.getValue().specieProperty());

        TableColumn<AnimalItemVM, String> c4 = new TableColumn<>("Alimentație");
        c4.setCellValueFactory(data -> data.getValue().alimentatieProperty());

        TableColumn<AnimalItemVM, String> c5 = new TableColumn<>("Habitat");
        c5.setCellValueFactory(data -> data.getValue().habitatProperty());

        TableColumn<AnimalItemVM, Number> c6 = new TableColumn<>("Vârstă");
        c6.setCellValueFactory(data -> data.getValue().varstaMedieProperty());

        table.getColumns().addAll(c1, c2, c3, c4, c5, c6);
        table.setItems(vm.getAnimals());

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> vm.selectedAnimalProperty().set(newVal)
        );

        Button add = new Button("ADD");
        Button update = new Button("UPDATE");
        Button delete = new Button("DELETE");
        Button viewAll = new Button("VIEW ALL");
        Button filter = new Button("FILTER");
        Button clear = new Button("CLEAR");

        add.setOnAction(e -> vm.addAnimal());
        update.setOnAction(e -> vm.updateAnimal());
        delete.setOnAction(e -> vm.deleteAnimal());
        viewAll.setOnAction(e -> vm.refreshAnimals());
        filter.setOnAction(e -> vm.filterAnimals());
        clear.setOnAction(e -> vm.clearForm());

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.addRow(0, new Label("ID selectat:"), txtId);
        form.addRow(1, new Label("Categorie:"), txtCategorie);
        form.addRow(2, new Label("Specie:"), txtSpecie);
        form.addRow(3, new Label("Alimentație:"), txtAlimentatie);
        form.addRow(4, new Label("Habitat:"), txtHabitat);
        form.addRow(5, new Label("Vârstă:"), txtVarsta);

        HBox buttons = new HBox(10, add, update, delete, viewAll, clear);

        GridPane filters = new GridPane();
        filters.setHgap(10);
        filters.setVgap(10);

        filters.addRow(0, new Label("Specie:"), txtFilterSpecie);
        filters.addRow(1, new Label("Alimentație:"), txtFilterAlimentatie);
        filters.addRow(2, new Label("Habitat:"), txtFilterHabitat);
        filters.add(filter, 1, 3);

        VBox root = new VBox(12,
                new Label("Animale"),
                form,
                buttons,
                new Separator(),
                filters,
                table
        );

        root.setPadding(new Insets(15));
        VBox.setVgrow(table, Priority.ALWAYS);

        return root;
    }
}