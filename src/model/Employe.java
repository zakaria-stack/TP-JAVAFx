package model;

public abstract class Employe {

    protected int id;
    protected String nom;
    protected int age;
    protected String dateEntree;

    private static int cpt = 1;

    public Employe(String nom, int age, String dateEntree) {
        this.id = cpt++;
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
    }
    
    public void setId(int id) {this.id = id;}
    public int getId() { return id; }
    
    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getDateEntree() { return dateEntree; }

    public void setNom(String nom) { this.nom = nom; }

    public abstract double calculerSalaire();
}
