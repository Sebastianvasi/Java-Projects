package model;

public class Animal {

    private int animalID;
    private String categorie;
    private String specie;
    private String alimentatie;
    private String habitat;
    private int varstaMedie;

    public Animal(int animalID, String categorie, String specie,
                  String alimentatie, String habitat, int varstaMedie) {

        this.animalID = animalID;
        this.categorie = categorie;
        this.specie = specie;
        this.alimentatie = alimentatie;
        this.habitat = habitat;
        this.varstaMedie = varstaMedie;
    }

    public int getAnimalID() {
        return animalID;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getSpecie() {
        return specie;
    }

    public String getAlimentatie() {
        return alimentatie;
    }

    public String getHabitat() {
        return habitat;
    }

    public int getVarstaMedie() {
        return varstaMedie;
    }

    @Override
    public String toString() {
        return animalID + " | " + specie + " | " + categorie;

    }
}