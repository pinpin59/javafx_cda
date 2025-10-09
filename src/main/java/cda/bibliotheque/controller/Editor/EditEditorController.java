package cda.bibliotheque.controller.Editor;

import java.io.IOException;

import cda.bibliotheque.App;
import cda.bibliotheque.dao.BookDAO;
import cda.bibliotheque.dao.EditorDAO;
import cda.bibliotheque.model.Book;
import cda.bibliotheque.model.Editor;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class EditEditorController {
    private final ObjectProperty<Editor> editor = new SimpleObjectProperty<>();
    private final EditorDAO editorDAO = new EditorDAO();
    @FXML
    private TextField inputLabel;

    @FXML
    private DatePicker inputCreatedAt;

    public void initialize() {
        editor.addListener((obs, oldEditor, newEditor) -> {
            if (newEditor != null) {
                inputLabel.setText(newEditor.getLabel());
                inputCreatedAt.setValue(newEditor.getCreated_at());
            }
        });
    }

    @FXML
    void submit(ActionEvent event) throws IOException {
        Editor newEditor = editor.get();
        newEditor.setLabel(inputLabel.getText());
        newEditor.setCreated_at(inputCreatedAt.getValue());
        editorDAO.updateEditor(newEditor);
        App.setRoot("editors/editors");
    }

    public EditEditorController() {

    }

    public void setEditor(Editor editor) {
        this.editor.set(editor);
    }
}
