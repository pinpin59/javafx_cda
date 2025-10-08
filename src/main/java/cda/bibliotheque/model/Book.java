package cda.bibliotheque.model;

import java.sql.Date;
import java.time.LocalDate;

public class Book {
    private int id;
    private String title;
    private LocalDate release_date;
    private boolean isAvailable;

    public Book() {
    }

    public Book(int id, String title, LocalDate release_date, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.release_date = release_date;
        this.isAvailable = isAvailable;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Date getRelease_date() {
        return Date.valueOf(release_date);
    }

    public LocalDate getReleaseDate() {
        return release_date;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setRelease_date(LocalDate release_date) {
        this.release_date = release_date;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

}
