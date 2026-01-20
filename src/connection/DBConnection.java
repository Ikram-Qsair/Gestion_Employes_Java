package connection; // Nom du package correspondant à votre structure Eclipse

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    // Configuration des détails de la base de données
    // Base de données : gestion_ocp | Mot de passe : admin
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_ocp";
    private static final String USER = "root";
    private static final String PASSWORD = "admin"; 

    /**
     * Méthode pour établir la connexion avec la base de données
     * @return Connection objet
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Chargement du pilote JDBC pour MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Tentative de connexion
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion bien rétablie !!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Erreur : Pilote JDBC non trouvé.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Erreur : Impossible de se connecter à la base de données.");
            e.printStackTrace();
        }
        return connection;
    }

    // Test de la connexion
    public static void main(String[] args) {
        getConnection();
    }
}