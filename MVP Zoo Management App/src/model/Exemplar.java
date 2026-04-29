package model;

public class Exemplar {

    private int exemplarID;
    private int animalID;
    private String imagine;
    private String locatie;
    private int varsta;
    private double greutate;

    public Exemplar(int exemplarID, int animalID, String imagine,
                    String locatie, int varsta, double greutate) {

        this.exemplarID = exemplarID;
        this.animalID = animalID;
        this.imagine = imagine;
        this.locatie = locatie;
        this.varsta = varsta;
        this.greutate = greutate;
    }

    public int getExemplarID() {
        return exemplarID;
    }

    public int getAnimalID() {
        return animalID;
    }

    public String getImagine() {
        return imagine;
    }

    public String getLocatie() {
        return locatie;
    }

    public int getVarsta() {
        return varsta;
    }

    public double getGreutate() {
        return greutate;
    }

    @Override
    public String toString()
    {
        return "ID:" + exemplarID + " Animal:" + animalID +
                " Locatie:" + locatie + " Varsta:" + varsta;
    }
}