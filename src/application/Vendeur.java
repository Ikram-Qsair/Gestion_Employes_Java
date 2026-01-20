package application;

/**
 * Classe finale pour le Vendeur - Implémentation du calcul avec commission
 */
public class Vendeur extends Employe {

    /**
     * Constructeur pour le Vendeur
     * @param id Identifiant
     * @param nom Nom
     * @param age Âge
     * @param dateEntree Date d'entrée
     * @param salaire Salaire de base
     */
    public Vendeur(int id, String nom, int age, String dateEntree, double salaire) {
        super(id, nom, age, dateEntree, salaire);
    }

    /**
     * Implémentation obligatoire de la méthode abstraite
     */
    @Override
    public void calculerSalaire() {
        // Logique : Le vendeur a un calcul basé sur le chiffre d'affaires
        System.out.println("Calcul du salaire pour le Vendeur : " + getNom());
    }

    /**
     * Calcul du salaire final incluant une commission (ex: 20%)
     * @param chiffreAffaires La valeur saisie dans le champ 'Valeur' de l'interface
     * @return Le salaire total avec commission
     */
    public double calculerSalaireAvecCommission(double chiffreAffaires) {
        // Exemple : Salaire de base + 20% des ventes
        return getSalaire() + (chiffreAffaires * 0.2);
    }
}