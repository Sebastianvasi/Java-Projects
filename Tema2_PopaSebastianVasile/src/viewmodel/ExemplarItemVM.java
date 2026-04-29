package org.example.viewmodel;

import javafx.beans.property.*;

public class ExemplarItemVM {
    private final IntegerProperty exemplarID = new SimpleIntegerProperty();
    private final IntegerProperty animalID = new SimpleIntegerProperty();
    private final StringProperty imagine = new SimpleStringProperty("");
    private final StringProperty locatie = new SimpleStringProperty("");
    private final IntegerProperty varsta = new SimpleIntegerProperty();
    private final DoubleProperty greutate = new SimpleDoubleProperty();

    public ExemplarItemVM(int exemplarID, int animalID, String imagine, String locatie, int varsta, double greutate) {
        this.exemplarID.set(exemplarID);
        this.animalID.set(animalID);
        this.imagine.set(imagine == null ? "" : imagine);
        this.locatie.set(locatie);
        this.varsta.set(varsta);
        this.greutate.set(greutate);
    }

    public IntegerProperty exemplarIDProperty() {
        return exemplarID;
    }

    public IntegerProperty animalIDProperty() {
        return animalID;
    }

    public StringProperty imagineProperty() {
        return imagine;
    }

    public StringProperty locatieProperty() {
        return locatie;
    }

    public IntegerProperty varstaProperty() {
        return varsta;
    }

    public DoubleProperty greutateProperty() {
        return greutate;
    }

    public int getExemplarID() {
        return exemplarID.get();
    }

    public int getAnimalID() {
        return animalID.get();
    }

    public String getImagine() {
        return imagine.get();
    }

    public String getLocatie() {
        return locatie.get();
    }

    public int getVarsta() {
        return varsta.get();
    }

    public double getGreutate() {
        return greutate.get();
    }
}