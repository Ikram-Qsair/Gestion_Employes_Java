package application;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import connection.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class Controller implements Initializable {

    // Éléments de l'interface FXML
    @FXML private TextField txtNom, txtAge, txtDate, txtSalaire, txtValeur;
    @FXML private ComboBox<String> cbType;
    @FXML private Label lblSalaireMoyen;
    @FXML private TableView<Employe> tableEmployes;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colNom;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalaire;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Liaison des colonnes avec les attributs de la classe Employe
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));
        colSalaire.setCellValueFactory(new PropertyValueFactory<>("salaire"));

        // Initialisation du ComboBox
        if (cbType != null) {
            cbType.getItems().clear();
            cbType.getItems().addAll("Manager", "Vendeur", "Technicien");
        }
        
        // Listener : Remplir les champs quand on clique sur une ligne du tableau
        tableEmployes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNom.setText(newSelection.getNom());
                txtAge.setText(String.valueOf(newSelection.getAge()));
                txtDate.setText(newSelection.getDateEntree());
                txtSalaire.setText(String.valueOf(newSelection.getSalaire()));
            }
        });

        afficherAction(); // Charger les données au démarrage
    }

    @FXML
    private void ajouterAction() {
        // Vérification de sécurité : éviter les champs vides
        if (champsVides()) return;

        String sql = "INSERT INTO Employe (nom, age, date_entree, type_employe, valeur, salaire) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String type = cbType.getValue();
            double base = Double.parseDouble(txtSalaire.getText());
            double val = Double.parseDouble(txtValeur.getText());
            
            // Calcul du salaire final selon la logique métier (Etape 8 & 9)
            double result = calculerSalaireFinal(type, base, val);

            pstmt.setString(1, txtNom.getText());
            pstmt.setInt(2, Integer.parseInt(txtAge.getText()));
            pstmt.setString(3, txtDate.getText());
            pstmt.setString(4, type);
            pstmt.setDouble(5, val);
            pstmt.setDouble(6, result);
            
            pstmt.executeUpdate();
            afficherAction(); 
            clearFields();
            
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void modifierAction() {
        Employe selected = tableEmployes.getSelectionModel().getSelectedItem();
        if (selected != null && !champsVides()) {
            String sql = "UPDATE Employe SET nom=?, age=?, date_entree=?, salaire=? WHERE id=?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setString(1, txtNom.getText());
                pstmt.setInt(2, Integer.parseInt(txtAge.getText()));
                pstmt.setString(3, txtDate.getText());
                pstmt.setDouble(4, Double.parseDouble(txtSalaire.getText()));
                pstmt.setInt(5, selected.getId());
                
                pstmt.executeUpdate();
                afficherAction();
                clearFields();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    @FXML
    private void supprimerAction() {
        Employe selected = tableEmployes.getSelectionModel().getSelectedItem();
        if (selected != null) {
            String sql = "DELETE FROM Employe WHERE id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, selected.getId());
                pstmt.executeUpdate();
                afficherAction();
            } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    @FXML
    private void afficherAction() {
        ObservableList<Employe> liste = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Employe";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String type = rs.getString("type_employe");
                double s = rs.getDouble("salaire");
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                String date = rs.getString("date_entree");

                // Utilisation du polymorphisme pour créer les instances
                if ("Manager".equals(type)) 
                    liste.add(new Manager(id, nom, age, date, s));
                else if ("Vendeur".equals(type)) 
                    liste.add(new Vendeur(id, nom, age, date, s));
                else 
                    liste.add(new Technicien(id, nom, age, date, s));
            }
            tableEmployes.setItems(liste);
            calculerSalaireMoyen();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @FXML
    private void salaireMoyenAction() {
        calculerSalaireMoyen();
    }

    private void calculerSalaireMoyen() {
        double total = 0;
        int count = tableEmployes.getItems().size();
        for (Employe e : tableEmployes.getItems()) {
            total += e.getSalaire();
        }
        double moyen = (count > 0) ? total / count : 0;
        lblSalaireMoyen.setText(String.format("Moyenne : %.2f Dhs", moyen));
    }

    // Méthode pour calculer le salaire selon le type d'employé
    private double calculerSalaireFinal(String type, double base, double val) {
        if ("Manager".equals(type)) return base + val;
        if ("Vendeur".equals(type)) return base + (val * 0.2);
        return base + (val * 5); // Cas Technicien
    }

    // Vérifier si les champs sont vides
    private boolean champsVides() {
        if (txtNom.getText().isEmpty() || txtSalaire.getText().isEmpty() || 
            txtValeur.getText().isEmpty() || cbType.getValue() == null) {
            System.out.println("Veuillez remplir tous les champs !");
            return true;
        }
        return false;
    }

    private void clearFields() {
        txtNom.clear();
        txtAge.clear();
        txtDate.clear();
        txtSalaire.clear();
        txtValeur.clear();
    }
}