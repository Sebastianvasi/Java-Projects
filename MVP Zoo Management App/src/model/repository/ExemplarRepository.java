package model.repository;

import database.DatabaseConnection;
import model.Exemplar;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExemplarRepository {

    public void addExemplar(Exemplar e) {
        String sql = "INSERT INTO Exemplar(animalID, imagine, locatie, varsta, greutate) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getAnimalID());
            stmt.setString(2, e.getImagine());
            stmt.setString(3, e.getLocatie());
            stmt.setInt(4, e.getVarsta());
            stmt.setDouble(5, e.getGreutate());

            stmt.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void deleteExemplar(int id) {
        String sql = "DELETE FROM Exemplar WHERE exemplarID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateExemplar(Exemplar e) {
        String sql = "UPDATE Exemplar SET animalID = ?, imagine = ?, locatie = ?, varsta = ?, greutate = ? WHERE exemplarID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, e.getAnimalID());
            stmt.setString(2, e.getImagine());
            stmt.setString(3, e.getLocatie());
            stmt.setInt(4, e.getVarsta());
            stmt.setDouble(5, e.getGreutate());
            stmt.setInt(6, e.getExemplarID());

            stmt.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public List<Exemplar> getAllExemplare() {
        List<Exemplar> list = new ArrayList<>();

        String sql = "SELECT * FROM Exemplar";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Exemplar(
                        rs.getInt("exemplarID"),
                        rs.getInt("animalID"),
                        rs.getString("imagine"),
                        rs.getString("locatie"),
                        rs.getInt("varsta"),
                        rs.getDouble("greutate")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Exemplar> getBySpecie(String specie) {

        List<Exemplar> list = new ArrayList<>();

        String sql = """
        SELECT e.*
        FROM Exemplar e
        JOIN Animal a ON e.animalID = a.animalID
        WHERE LOWER(a.specie) LIKE ?
    """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + specie.toLowerCase() + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Exemplar(
                        rs.getInt("exemplarID"),
                        rs.getInt("animalID"),
                        rs.getString("imagine"),
                        rs.getString("locatie"),
                        rs.getInt("varsta"),
                        rs.getDouble("greutate")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}