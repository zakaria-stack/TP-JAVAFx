package model;

import java.util.ArrayList;

public class Personnel {

    private ArrayList<Employe> employes;

    public Personnel() {
        this.employes = new ArrayList<>();
    }

    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }

    public void afficherSalaires() {
        for (Employe e : employes) {
            System.out.println(
                "Le " + e.getClass().getSimpleName() +
                " " + e.getNom() +
                " gagne " + e.calculerSalaire() + " ."
            );
        }
    }

    public double salaireMoyen() {
        if (employes.isEmpty()) return 0.0;

        double somme = 0.0;
        for (Employe e : employes) {
            somme += e.calculerSalaire();
        }
        return somme / employes.size();
    }
}
