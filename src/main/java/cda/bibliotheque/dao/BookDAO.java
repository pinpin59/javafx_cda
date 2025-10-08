package cda.bibliotheque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cda.bibliotheque.model.Author;
import cda.bibliotheque.model.Book;

public class BookDAO {
    // Methods for accessing the database will be added here
    private Connection connection;

    public BookDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // CREATE TABLE books(
    // id INT AUTO_INCREMENT,
    // title VARCHAR(255) NOT NULL,
    // release_date DATE,
    // isAvailable TINYINT(1),
    // PRIMARY KEY(id)
    // );

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author_id, published_date FROM books;";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDate("published_date").toLocalDate(),
                        rs.getBoolean("isAvailable")));
            }
        } catch (SQLException e) {
            System.err.println("Erreur de la récupération dans getAllBooks -> " + e.getMessage());
        }
        return books;
    }

    // Example method to add a book (to be implemented)
    // public void addBook(Book book) {
    // String sql = "INSERT INTO books (title, author_id, published_date) VALUES (?,
    // ?, ?)";
    // try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
    // pstmt.setString(1, book.getTitle());
    // pstmt.setInt(2, book.getAuthorId());
    // pstmt.setDate(3, book.getPublishedDate());
    // pstmt.executeUpdate();
    // } catch (SQLException e) {
    // System.err.println("Erreur de la récupération dans getAllAuthors -> " +
    // e.getMessage());
    // }
    // }

    // // Example method to add a book (to be implemented)
    // public void addBook() {
    // // Implementation will go here
    // }

    // // Example method to update a book (to be implemented)
    // public void updateBook() {
    // // Implementation will go here
    // }

}
