package cda.bibliotheque.controller.Editor;

import java.io.IOException;
import javafx.scene.control.DatePicker;
import cda.bibliotheque.App;
import cda.bibliotheque.dao.EditorDAO;
import cda.bibliotheque.model.Editor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.TextField;

public class CreateEditorController {

    @FXML
    private TextField inputLabel;
    private final EditorDAO editorDAO = new EditorDAO();

    @FXML
    private DatePicker inputCreatedAt;

    @FXML
    void submit(ActionEvent event) throws IOException {
        Editor editor = new Editor();
        editor.setLabel(inputLabel.getText());
        editor.setCreated_at(inputCreatedAt.getValue());
        editorDAO.addEditor(editor);
        App.setRoot("editors/editors");
    }
}
