package presenter;

import model.Animal;
import model.Exemplar;
import model.repository.AnimalRepository;
import model.repository.ExemplarRepository;
import view.IZooView;

import java.util.List;

public class ZooPresenter {

    private IZooView view;
    private AnimalRepository animalRepo = new AnimalRepository();
    private ExemplarRepository exemplarRepo = new ExemplarRepository();

    public ZooPresenter(IZooView view) {
        this.view = view;
    }

    public void addAnimal(String categorie, String specie, String alimentatie, String habitat, int varsta) {
        animalRepo.addAnimal(new Animal(0, categorie, specie, alimentatie, habitat, varsta));
        view.showMessage("Animal adaugat");
    }

    public void deleteAnimal(int id) {
        animalRepo.deleteAnimal(id);
        view.showMessage("Animal sters");
    }

    public void updateAnimal(int id, String categorie, String specie, String alimentatie, String habitat, int varsta) {
        animalRepo.updateAnimal(new Animal(id, categorie, specie, alimentatie, habitat, varsta));
        view.showMessage("Animal actualizat");
    }

    public void loadAnimals() {
        displayAnimals(animalRepo.getAllAnimals());
    }

    public void sortAnimals() {
        displayAnimals(animalRepo.getSortedBySpecie());
    }

    public void filterAnimals(String s, String a, String h) {
        displayAnimals(animalRepo.filter(s, a, h));
    }

    private void displayAnimals(List<Animal> animals) {

        Object[][] data = animals.stream()
                .map(a -> new Object[]{
                        a.getAnimalID(),
                        a.getCategorie(),
                        a.getSpecie(),
                        a.getAlimentatie(),
                        a.getHabitat(),
                        a.getVarstaMedie()
                })
                .toArray(Object[][]::new);

        view.displayTable(
                new String[]{"ID","Categorie","Specie","Alimentatie","Habitat","Varsta"},
                data
        );
    }

    public void addExemplar(int animalID, String imagine, String locatie, int varsta, double greutate) {
        exemplarRepo.addExemplar(new Exemplar(0, animalID, imagine, locatie, varsta, greutate));
        view.showMessage("Exemplar adaugat");
    }

    public void deleteExemplar(int id) {
        exemplarRepo.deleteExemplar(id);
        view.showMessage("Exemplar sters");
    }

    public void updateExemplar(int id, int animalID, String imagine, String locatie, int varsta, double greutate) {
        exemplarRepo.updateExemplar(new Exemplar(id, animalID, imagine, locatie, varsta, greutate));
        view.showMessage("Exemplar actualizat");
    }

    public void loadExemplare() {
        displayExemplare(exemplarRepo.getAllExemplare());
    }

    public void searchExemplare(String specie) {
        displayExemplare(exemplarRepo.getBySpecie(specie));
    }

    private void displayExemplare(List<Exemplar> exemplare) {

        Object[][] data = exemplare.stream()
                .map(e -> new Object[]{
                        e.getExemplarID(),
                        e.getAnimalID(),
                        e.getImagine(),
                        e.getLocatie(),
                        e.getVarsta(),
                        e.getGreutate()
                })
                .toArray(Object[][]::new);

        view.displayTable(
                new String[]{"ID","AnimalID","Imagine","Locatie","Varsta","Greutate"},
                data
        );
    }
}