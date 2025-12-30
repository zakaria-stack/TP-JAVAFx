package model;

public class Producteur extends Employe {

    private double valeurProduction;
    private static final double TAUX = 5;

    public Producteur(String nom, int age, String dateEntree, double valeurProduction) {
        super(nom, age, dateEntree);
        this.valeurProduction = valeurProduction;
    }

    @Override
    public double calculerSalaire() {
        return valeurProduction * TAUX;
    }
}
