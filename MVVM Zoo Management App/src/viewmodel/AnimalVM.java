package org.example.viewmodel;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.model.Animal;
import org.example.model.repository.AnimalRepository;
import org.example.model.repository.ExemplarRepository;
import org.example.viewmodel.commands.CommandRelay;

import java.util.List;

public class AnimalVM {

    private final CommandRelay command =
            new CommandRelay(new AnimalRepository(), new ExemplarRepository());

    private final IntegerProperty animalID = new SimpleIntegerProperty();
    private final StringProperty categorie = new SimpleStringProperty("");
    private final StringProperty specie = new SimpleStringProperty("");
    private final StringProperty alimentatie = new SimpleStringProperty("");
    private final StringProperty habitat = new SimpleStringProperty("");
    private final IntegerProperty varstaMedie = new SimpleIntegerProperty();

    private final StringProperty filterSpecie = new SimpleStringProperty("");
    private final StringProperty filterAlimentatie = new SimpleStringProperty("");
    private final StringProperty filterHabitat = new SimpleStringProperty("");

    private final ObservableList<AnimalItemVM> animals = FXCollections.observableArrayList();
    private final ObjectProperty<AnimalItemVM> selectedAnimal = new SimpleObjectProperty<>();

    public AnimalVM() {
        selectedAnimal.addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                animalID.set(newVal.getAnimalID());
                categorie.set(newVal.getCategorie());
                specie.set(newVal.getSpecie());
                alimentatie.set(newVal.getAlimentatie());
                habitat.set(newVal.getHabitat());
                varstaMedie.set(newVal.getVarstaMedie());
            }
        });
    }

    public void addAnimal() {
        Animal a = build();
        command.addAnimal(a);
        refreshAnimals();
    }

    public void updateAnimal() {
        Animal a = build();
        a.setAnimalID(animalID.get());
        command.updateAnimal(a);
        refreshAnimals();
    }

    public void deleteAnimal() {
        command.deleteAnimal(animalID.get());
        refreshAnimals();
    }

    public void refreshAnimals() {
        List<Animal> list = command.getAllAnimals();

        animals.setAll(list.stream()
                .map(a -> new AnimalItemVM(
                        a.getAnimalID(),
                        a.getCategorie(),
                        a.getSpecie(),
                        a.getAlimentatie(),
                        a.getHabitat(),
                        a.getVarstaMedie()))
                .toList());
    }

    public void filterAnimals() {
        List<Animal> list = command.filterAnimals(
                filterSpecie.get(),
                filterAlimentatie.get(),
                filterHabitat.get()
        );

        animals.setAll(list.stream()
                .map(a -> new AnimalItemVM(
                        a.getAnimalID(),
                        a.getCategorie(),
                        a.getSpecie(),
                        a.getAlimentatie(),
                        a.getHabitat(),
                        a.getVarstaMedie()))
                .toList());
    }

    public void clearForm() {
        animalID.set(0);
        categorie.set("");
        specie.set("");
        alimentatie.set("");
        habitat.set("");
        varstaMedie.set(0);
        selectedAnimal.set(null);
    }

    private Animal build() {
        Animal a = new Animal();
        a.setCategorie(categorie.get());
        a.setSpecie(specie.get());
        a.setAlimentatie(alimentatie.get());
        a.setHabitat(habitat.get());
        a.setVarstaMedie(varstaMedie.get());
        return a;
    }

    public IntegerProperty animalIDProperty() { return animalID; }
    public StringProperty categorieProperty() { return categorie; }
    public StringProperty specieProperty() { return specie; }
    public StringProperty alimentatieProperty() { return alimentatie; }
    public StringProperty habitatProperty() { return habitat; }
    public IntegerProperty varstaMedieProperty() { return varstaMedie; }

    public StringProperty filterSpecieProperty() { return filterSpecie; }
    public StringProperty filterAlimentatieProperty() { return filterAlimentatie; }
    public StringProperty filterHabitatProperty() { return filterHabitat; }

    public ObservableList<AnimalItemVM> getAnimals() { return animals; }
    public ObjectProperty<AnimalItemVM> selectedAnimalProperty() { return selectedAnimal; }
}