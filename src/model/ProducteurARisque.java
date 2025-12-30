package model;

public class ProducteurARisque extends Producteur {

    public ProducteurARisque(String nom, int age, String date, double quantite){
        super(nom, age, date, quantite);
    }

    @Override
public double calculerSalaire() {
    return super.calculerSalaire() + 200;
}
}
