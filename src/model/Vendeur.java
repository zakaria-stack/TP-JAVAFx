package model;

public class Vendeur extends Employe {

    private double valeur;

    public Vendeur(String nom, int age, String dateEntree, double valeur) {
        super(nom, age, dateEntree);
        this.valeur = valeur;
    }

    @Override
    public double calculerSalaire() {
        return valeur * 0.2 + 1500;
    }
}
