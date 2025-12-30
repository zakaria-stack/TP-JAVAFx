package model;

public class Representant extends Commurtial {

    public Representant(String nom, int age, String date, double chiffreAff) {
        super(chiffreAff, nom, age, date);
    }

    @Override
    public double calculerSalaire() {
        return chiffreAff * 0.2 + 800;
    }

    @Override
    public String getNom() {
        return "L'employe : " + nom;
    }
}
