package model;

public class ManutARisque extends Manutentionnaire {

    private static final double PRIME_RISQUE = 200;

    public ManutARisque(String nom, int age, String dateEntree, double heuresTravail) {
        super(nom, age, dateEntree, heuresTravail);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + PRIME_RISQUE;
    }
}
