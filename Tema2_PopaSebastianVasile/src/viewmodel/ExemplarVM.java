package org.example.viewmodel;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import org.example.model.Exemplar;
import org.example.model.repository.AnimalRepository;
import org.example.model.repository.ExemplarRepository;
import org.example.viewmodel.commands.CommandRelay;

import java.io.File;
import java.util.List;

public class ExemplarVM {

    private final CommandRelay command =
            new CommandRelay(new AnimalRepository(), new ExemplarRepository());

    private final IntegerProperty exemplarID = new SimpleIntegerProperty();
    private final IntegerProperty animalID = new SimpleIntegerProperty();
    private final StringProperty imagine = new SimpleStringProperty("");
    private final StringProperty locatie = new SimpleStringProperty("");
    private final IntegerProperty varsta = new SimpleIntegerProperty();
    private final DoubleProperty greutate = new SimpleDoubleProperty();

    private final StringProperty searchSpecie = new SimpleStringProperty("");
    private final StringProperty message = new SimpleStringProperty("");

    private final ObservableList<ExemplarItemVM> exemplare = FXCollections.observableArrayList();
    private final ObjectProperty<ExemplarItemVM> selectedExemplar = new SimpleObjectProperty<>();
    private final ObjectProperty<Image> selectedImage = new SimpleObjectProperty<>();

    public ExemplarVM() {
        selectedExemplar.addListener((obs, o, n) -> {
            if (n != null) {
                exemplarID.set(n.getExemplarID());
                animalID.set(n.getAnimalID());
                imagine.set(n.getImagine());
                locatie.set(n.getLocatie());
                varsta.set(n.getVarsta());
                greutate.set(n.getGreutate());
                loadImage(n.getImagine());
            }
        });
    }

    public void addExemplar() {
        try {
            validate(false);
            command.addExemplar(build());
            refreshExemplare();
            clearForm();
            message.set("Exemplar adăugat cu succes.");
        } catch (Exception e) {
            message.set("Eroare ADD: " + e.getMessage());
        }
    }

    public void updateExemplar() {
        try {
            validate(true);
            Exemplar e = build();
            e.setExemplarID(exemplarID.get());
            command.updateExemplar(e);
            refreshExemplare();
            message.set("Exemplar actualizat.");
        } catch (Exception e) {
            message.set("Eroare UPDATE: " + e.getMessage());
        }
    }

    public void deleteExemplar() {
        try {
            if (exemplarID.get() <= 0)
                throw new RuntimeException("Selectează un exemplar!");

            command.deleteExemplar(exemplarID.get());
            refreshExemplare();
            clearForm();
            message.set("Exemplar șters.");
        } catch (Exception e) {
            message.set("Eroare DELETE: " + e.getMessage());
        }
    }

    public void refreshExemplare() {
        try {
            List<Exemplar> list = command.getAllExemplare();

            exemplare.setAll(list.stream()
                    .map(e -> new ExemplarItemVM(
                            e.getExemplarID(),
                            e.getAnimalID(),
                            e.getImagine(),
                            e.getLocatie(),
                            e.getVarsta(),
                            e.getGreutate()))
                    .toList());

            message.set("Lista încărcată.");
        } catch (Exception e) {
            message.set("Eroare LOAD: " + e.getMessage());
        }
    }

    public void searchBySpecie() {
        try {
            if (searchSpecie.get() == null || searchSpecie.get().isBlank()) {
                refreshExemplare();
                return;
            }

            List<Exemplar> list = command.searchBySpecie(searchSpecie.get());

            exemplare.setAll(list.stream()
                    .map(e -> new ExemplarItemVM(
                            e.getExemplarID(),
                            e.getAnimalID(),
                            e.getImagine(),
                            e.getLocatie(),
                            e.getVarsta(),
                            e.getGreutate()))
                    .toList());

            if (!exemplare.isEmpty()) {
                selectedExemplar.set(exemplare.get(0));
                message.set("Căutare efectuată.");
            } else {
                selectedImage.set(null);
                message.set("Nu există rezultate.");
            }

        } catch (Exception e) {
            message.set("Eroare SEARCH: " + e.getMessage());
        }
    }

    private void validate(boolean withId) {
        if (withId && exemplarID.get() <= 0)
            throw new RuntimeException("ID invalid.");

        if (animalID.get() <= 0)
            throw new RuntimeException("animalID trebuie să fie > 0.");

        if (locatie.get().isBlank())
            throw new RuntimeException("Locația este obligatorie.");

        if (greutate.get() <= 0)
            throw new RuntimeException("Greutatea trebuie > 0.");
    }

    private Exemplar build() {
        Exemplar e = new Exemplar();
        e.setAnimalID(animalID.get());
        e.setImagine(imagine.get());
        e.setLocatie(locatie.get());
        e.setVarsta(varsta.get());
        e.setGreutate(greutate.get());
        return e;
    }

    public void clearForm() {
        exemplarID.set(0);
        animalID.set(0);
        imagine.set("");
        locatie.set("");
        varsta.set(0);
        greutate.set(0);

        selectedExemplar.set(null);
        selectedImage.set(null);
    }

    private void loadImage(String path) {
        try {
            if (path == null || path.isBlank()) {
                selectedImage.set(null);
                return;
            }

            File file = new File(path);
            if (file.exists()) {
                selectedImage.set(new Image(file.toURI().toString()));
            } else {
                selectedImage.set(null);
                message.set("Imaginea nu există: " + path);
            }
        } catch (Exception e) {
            selectedImage.set(null);
            message.set("Eroare imagine.");
        }
    }

    public IntegerProperty exemplarIDProperty() { return exemplarID; }
    public IntegerProperty animalIDProperty() { return animalID; }
    public StringProperty imagineProperty() { return imagine; }
    public StringProperty locatieProperty() { return locatie; }
    public IntegerProperty varstaProperty() { return varsta; }
    public DoubleProperty greutateProperty() { return greutate; }

    public StringProperty searchSpecieProperty() { return searchSpecie; }
    public StringProperty messageProperty() { return message; }

    public ObservableList<ExemplarItemVM> getExemplare() { return exemplare; }
    public ObjectProperty<ExemplarItemVM> selectedExemplarProperty() { return selectedExemplar; }
    public ObjectProperty<Image> selectedImageProperty() { return selectedImage; }
}