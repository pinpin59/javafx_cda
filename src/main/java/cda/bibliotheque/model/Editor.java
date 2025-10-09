package cda.bibliotheque.model;

import java.time.LocalDate;

public class Editor {
    private int id;
    private String label;
    private LocalDate created_at;

    public Editor() {
    }

    public Editor(int id, String label, LocalDate created_at) {
        this.id = id;
        this.label = label;
        this.created_at = created_at;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public LocalDate getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDate created_at) {
        this.created_at = created_at;
    }

}
