package application;

/**
 * Classe finale pour le Manager - Version corrigée
 */
public class Manager extends Employe {

    /**
     * Constructeur complet pour le Manager
     * @param id Identifiant unique
     * @param nom Nom de l'employé
     * @param age Âge de l'employé
     * @param dateEntree Date d'embauche
     * @param salaire Salaire de base
     */
    public Manager(int id, String nom, int age, String dateEntree, double salaire) {
        super(id, nom, age, dateEntree, salaire);
    }

    /**
     * Implémentation de la méthode de calcul du salaire
     * Correction du nom de la méthode : calculerSalaire
     */
    @Override
    public void calculerSalaire() {
        // Logique : Le manager touche son salaire de base plus une prime
        System.out.println("Calcul du salaire final pour le Manager : " + getNom());
    }

    /**
     * Calcul spécifique avec la prime de l'interface
     * @param prime Valeur saisie dans l'interface
     * @return Résultat final
     */
    public double calculerSalaireAvecPrime(double prime) {
        return getSalaire() + prime;
    }
}