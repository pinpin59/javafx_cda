package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cda.bibliotheque.model.Editor;

public class EditorDAO {
    private final Connection connection;

    public EditorDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Editor> getAllEditors() {
        List<Editor> editors = new ArrayList<>();
        String sql = "SELECT id, label, created_at FROM editor;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                editors.add(new Editor(
                        rs.getInt("id"),
                        rs.getNString("label"),
                        rs.getDate("created_at").toLocalDate()));
            }
        } catch (Exception e) {
            System.err.println("Erreur de la récupération dans getAllEditors -> " + e.getMessage());
        }
        return editors;
    }

    public void addEditor(Editor editor) {
        String sql = "INSERT INTO editor (label, created_at) VALUES (?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, editor.getLabel());
            pstmt.setDate(2, java.sql.Date.valueOf(editor.getCreated_at()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout de l'éditeur -> " + e.getMessage());
        }
    }

    public void deleteEditor(int id) {
        String sql = "DELETE FROM editor WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Suppression de l'éditeur effectué");
            } else {
                System.out.println("Aucun éditeur trouvé avec l'ID spécifié");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression de l'éditeur -> " + e.getMessage());
        }
    }

    public void updateEditor(Editor editor) {
        String sql = "UPDATE editor SET label = ?, created_at = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, editor.getLabel());
            pstmt.setDate(2, java.sql.Date.valueOf(editor.getCreated_at()));
            pstmt.setInt(3, editor.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Éditeur mis à jour");
            } else {
                System.out.println("Aucun éditeur trouvé avec l'ID spécifié");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour de l'éditeur -> " + e.getMessage());
        }
    }
}
