package org.example.model;

public class Animal {
    private int animalID;
    private String categorie;
    private String specie;
    private String alimentatie;
    private String habitat;
    private int varstaMedie;

    public int getAnimalID() {
        return animalID;
    }

    public void setAnimalID(int animalID) {
        this.animalID = animalID;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public String getAlimentatie() {
        return alimentatie;
    }

    public void setAlimentatie(String alimentatie) {
        this.alimentatie = alimentatie;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public int getVarstaMedie() {
        return varstaMedie;
    }

    public void setVarstaMedie(int varstaMedie) {
        this.varstaMedie = varstaMedie;
    }
}