package org.example.model.repository;

import org.example.database.DatabaseConnection;
import org.example.model.Animal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalRepository {

    public void add(Animal animal) {
        String sql = """
                INSERT INTO Animal(categorie, specie, alimentatie, habitat, varstaMedie)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, animal.getCategorie());
            statement.setString(2, animal.getSpecie());
            statement.setString(3, animal.getAlimentatie());
            statement.setString(4, animal.getHabitat());
            statement.setInt(5, animal.getVarstaMedie());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la adăugarea animalului.", e);
        }
    }

    public void update(Animal animal) {
        String sql = """
                UPDATE Animal
                SET categorie = ?, specie = ?, alimentatie = ?, habitat = ?, varstaMedie = ?
                WHERE animalID = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, animal.getCategorie());
            statement.setString(2, animal.getSpecie());
            statement.setString(3, animal.getAlimentatie());
            statement.setString(4, animal.getHabitat());
            statement.setInt(5, animal.getVarstaMedie());
            statement.setInt(6, animal.getAnimalID());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la actualizarea animalului.", e);
        }
    }

    public void delete(int animalId) {
        String sql = "DELETE FROM Animal WHERE animalID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, animalId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la ștergerea animalului.", e);
        }
    }

    public List<Animal> findAllSortedBySpecies() {
        String sql = "SELECT * FROM Animal ORDER BY specie ASC";
        List<Animal> list = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la încărcarea animalelor.", e);
        }

        return list;
    }

    public List<Animal> filter(String specie, String alimentatie, String habitat) {
        StringBuilder sql = new StringBuilder("SELECT * FROM Animal WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (specie != null && !specie.isBlank()) {
            sql.append(" AND LOWER(specie) LIKE ?");
            params.add("%" + specie.toLowerCase() + "%");
        }

        if (alimentatie != null && !alimentatie.isBlank()) {
            sql.append(" AND LOWER(alimentatie) LIKE ?");
            params.add("%" + alimentatie.toLowerCase() + "%");
        }

        if (habitat != null && !habitat.isBlank()) {
            sql.append(" AND LOWER(habitat) LIKE ?");
            params.add("%" + habitat.toLowerCase() + "%");
        }

        sql.append(" ORDER BY specie ASC");

        List<Animal> list = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                statement.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Eroare la filtrarea animalelor.", e);
        }

        return list;
    }

    public boolean existsById(int animalId) {
        String sql = "SELECT COUNT(*) FROM Animal WHERE animalID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, animalId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la verificarea animalului.", e);
        }

        return false;
    }

    private Animal map(ResultSet rs) throws SQLException {
        Animal animal = new Animal();
        animal.setAnimalID(rs.getInt("animalID"));
        animal.setCategorie(rs.getString("categorie"));
        animal.setSpecie(rs.getString("specie"));
        animal.setAlimentatie(rs.getString("alimentatie"));
        animal.setHabitat(rs.getString("habitat"));
        animal.setVarstaMedie(rs.getInt("varstaMedie"));
        return animal;
    }
}