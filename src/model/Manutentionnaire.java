package model;

public class Manutentionnaire extends Employe {

    protected double heuresTravail;
    private static final double TAUX = 65;

    public Manutentionnaire(String nom, int age, String dateEntree, double heuresTravail) {
        super(nom, age, dateEntree);
        this.heuresTravail = heuresTravail;
    }

    @Override
    public double calculerSalaire() {
        return heuresTravail * TAUX;
    }
}
