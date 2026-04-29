package model.repository;

import database.DatabaseConnection;
import model.Animal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalRepository {

    public void addAnimal(Animal animal) {

        String sql = "INSERT INTO Animal(categorie,specie,alimentatie,habitat,varstaMedie) VALUES (?,?,?,?,?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getCategorie());
            stmt.setString(2, animal.getSpecie());
            stmt.setString(3, animal.getAlimentatie());
            stmt.setString(4, animal.getHabitat());
            stmt.setInt(5, animal.getVarstaMedie());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteAnimal(int id) {

        String sql = "DELETE FROM Animal WHERE animalID=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateAnimal(Animal a) {

        String sql = "UPDATE Animal SET categorie=?, specie=?, alimentatie=?, habitat=?, varstaMedie=? WHERE animalID=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, a.getCategorie());
            stmt.setString(2, a.getSpecie());
            stmt.setString(3, a.getAlimentatie());
            stmt.setString(4, a.getHabitat());
            stmt.setInt(5, a.getVarstaMedie());
            stmt.setInt(6, a.getAnimalID());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Animal> getAllAnimals() {

        List<Animal> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Animal")) {

            while (rs.next()) {
                list.add(new Animal(
                        rs.getInt("animalID"),
                        rs.getString("categorie"),
                        rs.getString("specie"),
                        rs.getString("alimentatie"),
                        rs.getString("habitat"),
                        rs.getInt("varstaMedie")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Animal> getSortedBySpecie() {

        List<Animal> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Animal ORDER BY specie")) {

            while (rs.next()) {
                list.add(new Animal(
                        rs.getInt("animalID"),
                        rs.getString("categorie"),
                        rs.getString("specie"),
                        rs.getString("alimentatie"),
                        rs.getString("habitat"),
                        rs.getInt("varstaMedie")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Animal> filter(String specie, String alimentatie, String habitat) {

        List<Animal> list = new ArrayList<>();

        String sql = "SELECT * FROM Animal WHERE 1=1";

        if (specie != null && !specie.trim().isEmpty())
            sql += " AND LOWER(specie) LIKE ?";

        if (alimentatie != null && !alimentatie.trim().isEmpty())
            sql += " AND LOWER(alimentatie) LIKE ?";

        if (habitat != null && !habitat.trim().isEmpty())
            sql += " AND LOWER(habitat) LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            int i = 1;

            if (specie != null && !specie.trim().isEmpty())
                stmt.setString(i++, "%" + specie.toLowerCase().trim() + "%");

            if (alimentatie != null && !alimentatie.trim().isEmpty())
                stmt.setString(i++, "%" + alimentatie.toLowerCase().trim() + "%");

            if (habitat != null && !habitat.trim().isEmpty())
                stmt.setString(i++, "%" + habitat.toLowerCase().trim() + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Animal(
                        rs.getInt("animalID"),
                        rs.getString("categorie"),
                        rs.getString("specie"),
                        rs.getString("alimentatie"),
                        rs.getString("habitat"),
                        rs.getInt("varstaMedie")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}