package org.example.viewmodel.commands;

import org.example.model.Animal;
import org.example.model.Exemplar;
import org.example.model.repository.AnimalRepository;
import org.example.model.repository.ExemplarRepository;

import java.util.List;

public class CommandRelay {

    private final AnimalRepository animalRepo;
    private final ExemplarRepository exemplarRepo;

    public CommandRelay(AnimalRepository animalRepo, ExemplarRepository exemplarRepo) {
        this.animalRepo = animalRepo;
        this.exemplarRepo = exemplarRepo;
    }


    public void addAnimal(Animal a) {
        animalRepo.add(a);
    }

    public void updateAnimal(Animal a) {
        animalRepo.update(a);
    }

    public void deleteAnimal(int id) {
        animalRepo.delete(id);
    }

    public List<Animal> getAllAnimals() {
        return animalRepo.findAllSortedBySpecies();
    }

    public List<Animal> filterAnimals(String specie, String alimentatie, String habitat) {
        return animalRepo.filter(specie, alimentatie, habitat);
    }


    public void addExemplar(Exemplar e) {
        exemplarRepo.add(e);
    }

    public void updateExemplar(Exemplar e) {
        exemplarRepo.update(e);
    }

    public void deleteExemplar(int id) {
        exemplarRepo.delete(id);
    }

    public List<Exemplar> getAllExemplare() {
        return exemplarRepo.findAll();
    }

    public List<Exemplar> searchBySpecie(String specie) {
        return exemplarRepo.findBySpecies(specie);
    }
}