package application;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Classe mère Abstraite représentant un employé de base
 */
public abstract class Employe {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty nom;
    private final SimpleIntegerProperty age;
    private final SimpleStringProperty dateEntree;
    protected final SimpleDoubleProperty salaire;

    public Employe(int id, String nom, int age, String dateEntree, double salaire) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.age = new SimpleIntegerProperty(age);
        this.dateEntree = new SimpleStringProperty(dateEntree);
        this.salaire = new SimpleDoubleProperty(salaire);
    }

    // Getters pour JavaFX TableView
    public int getId() { return id.get(); }
    public String getNom() { return nom.get(); }
    public int getAge() { return age.get(); }
    public String getDateEntree() { return dateEntree.get(); }
    public double getSalaire() { return salaire.get(); }

    /**
     * Méthode abstraite pour calculer le salaire selon le type d'employé
     * Sera implémentée dans les classes filles
     */
    public abstract void calculerSalaire();
}
