package Models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Evenement {

    private int id;
    private String titre;
    private String theme;
    private LocalDate date;
    private LocalTime heure;
    private String lieu;
    private String description;

    public Evenement() {}

    public Evenement(int id, String titre, String theme, LocalDate date,
                     LocalTime heure, String lieu, String description) {
        this.id = id;
        this.titre = titre;
        this.theme = theme;
        this.date = date;
        this.heure = heure;
        this.lieu = lieu;
        this.description = description;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getHeure() { return heure; }
    public void setHeure(LocalTime heure) { this.heure = heure; }

    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

}
