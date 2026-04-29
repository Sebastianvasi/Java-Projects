package org.example.viewmodel;

import javafx.beans.property.*;

public class AnimalItemVM {
    private final IntegerProperty animalID = new SimpleIntegerProperty();
    private final StringProperty categorie = new SimpleStringProperty("");
    private final StringProperty specie = new SimpleStringProperty("");
    private final StringProperty alimentatie = new SimpleStringProperty("");
    private final StringProperty habitat = new SimpleStringProperty("");
    private final IntegerProperty varstaMedie = new SimpleIntegerProperty();

    public AnimalItemVM(int animalID, String categorie, String specie, String alimentatie, String habitat, int varstaMedie) {
        this.animalID.set(animalID);
        this.categorie.set(categorie);
        this.specie.set(specie);
        this.alimentatie.set(alimentatie);
        this.habitat.set(habitat);
        this.varstaMedie.set(varstaMedie);
    }

    public IntegerProperty animalIDProperty() {
        return animalID;
    }

    public StringProperty categorieProperty() {
        return categorie;
    }

    public StringProperty specieProperty() {
        return specie;
    }

    public StringProperty alimentatieProperty() {
        return alimentatie;
    }

    public StringProperty habitatProperty() {
        return habitat;
    }

    public IntegerProperty varstaMedieProperty() {
        return varstaMedie;
    }

    public int getAnimalID() {
        return animalID.get();
    }

    public String getCategorie() {
        return categorie.get();
    }

    public String getSpecie() {
        return specie.get();
    }

    public String getAlimentatie() {
        return alimentatie.get();
    }

    public String getHabitat() {
        return habitat.get();
    }

    public int getVarstaMedie() {
        return varstaMedie.get();
    }
}