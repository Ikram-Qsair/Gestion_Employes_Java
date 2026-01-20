package application;

/**
 * Classe finale pour le Technicien - Implémentation du calcul par unité
 */
public class Technicien extends Employe {

    /**
     * Constructeur pour le Technicien
     * @param id Identifiant
     * @param nom Nom
     * @param age Âge
     * @param dateEntree Date d'entrée
     * @param salaire Salaire de base
     */
    public Technicien(int id, String nom, int age, String dateEntree, double salaire) {
        super(id, nom, age, dateEntree, salaire);
    }

    /**
     * Implémentation obligatoire de la méthode calculerSalaire
     */
    @Override
    public void calculerSalaire() {
        // Logique : Le technicien a un calcul basé sur les unités produites
        System.out.println("Calcul du salaire pour le Technicien : " + getNom());
    }

    /**
     * Calcul du salaire final basé sur la production
     * @param unitesProduites La valeur saisie dans le champ 'Valeur' de l'interface
     * @return Le salaire total (Unités * 5 Dhs par exemple)
     */
    public double calculerSalaireParProduction(double unitesProduites) {
        // Exemple : Chaque unité produite donne un bonus de 5 Dhs
        return getSalaire() + (unitesProduites * 5);
    }
}