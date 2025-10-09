package cda.bibliotheque.controller.Book;

import java.io.IOException;
import java.time.LocalDate;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.model.Book;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class EditBookController {
    private final ObjectProperty<Book> book = new SimpleObjectProperty<>();
    private final BookDAO bookDAO = new BookDAO();

    @FXML
    private TextField inputTitle;

    @FXML
    private CheckBox inputIsAvailable;

    @FXML
    private DatePicker inputReleaseDate;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Book newBook = book.get();
        newBook.setTitle(inputTitle.getText());
        newBook.setAvailable(inputIsAvailable.isSelected());
        newBook.setRelease_date(inputReleaseDate.getValue());
        bookDAO.updateBook(newBook);
        App.setRoot("books/books");
    }

    @FXML
    public void initialize() {
        book.addListener((obs, oldBook, newBook) -> {
            if (newBook != null) {
                inputReleaseDate.setValue(newBook.getReleaseDate());
                inputTitle.setText(newBook.getTitle());
                inputIsAvailable.setSelected(newBook.isAvailable());
            }
        });
    }

    public EditBookController() {

    }

    public void setBook(Book book) {
        this.book.set(book);
    }
}
