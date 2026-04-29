package org.example.model.repository;

import org.example.database.DatabaseConnection;
import org.example.model.Exemplar;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExemplarRepository {

    public void add(Exemplar exemplar) {
        String sql = """
                INSERT INTO Exemplar(animalID, imagine, locatie, varsta, greutate)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, exemplar.getAnimalID());
            statement.setString(2, exemplar.getImagine());
            statement.setString(3, exemplar.getLocatie());
            statement.setInt(4, exemplar.getVarsta());
            statement.setDouble(5, exemplar.getGreutate());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la adăugarea exemplarului.", e);
        }
    }

    public void update(Exemplar exemplar) {
        String sql = """
                UPDATE Exemplar
                SET animalID = ?, imagine = ?, locatie = ?, varsta = ?, greutate = ?
                WHERE exemplarID = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, exemplar.getAnimalID());
            statement.setString(2, exemplar.getImagine());
            statement.setString(3, exemplar.getLocatie());
            statement.setInt(4, exemplar.getVarsta());
            statement.setDouble(5, exemplar.getGreutate());
            statement.setInt(6, exemplar.getExemplarID());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la actualizarea exemplarului.", e);
        }
    }

    public void delete(int exemplarId) {
        String sql = "DELETE FROM Exemplar WHERE exemplarID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, exemplarId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la ștergerea exemplarului.", e);
        }
    }

    public List<Exemplar> findAll() {
        String sql = "SELECT * FROM Exemplar ORDER BY exemplarID ASC";
        List<Exemplar> list = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Eroare la încărcarea exemplarelor.", e);
        }

        return list;
    }

    public List<Exemplar> findBySpecies(String specie) {
        String sql = """
                SELECT e.*
                FROM Exemplar e
                INNER JOIN Animal a ON e.animalID = a.animalID
                WHERE LOWER(a.specie) LIKE ?
                ORDER BY e.exemplarID ASC
                """;

        List<Exemplar> list = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "%" + specie.toLowerCase() + "%");

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Eroare la căutarea exemplarelor după specie.", e);
        }

        return list;
    }

    private Exemplar map(ResultSet rs) throws SQLException {
        Exemplar exemplar = new Exemplar();
        exemplar.setExemplarID(rs.getInt("exemplarID"));
        exemplar.setAnimalID(rs.getInt("animalID"));
        exemplar.setImagine(rs.getString("imagine"));
        exemplar.setLocatie(rs.getString("locatie"));
        exemplar.setVarsta(rs.getInt("varsta"));
        exemplar.setGreutate(rs.getDouble("greutate"));
        return exemplar;
    }
}