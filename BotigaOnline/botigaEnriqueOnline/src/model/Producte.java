package model;

// Representa un producte del cataleg
public class Producte {

    private int id;
    private String nom;
    private double preu;
    private int estoc;

    public Producte(int id, String nom, double preu, int estoc) {
        this.id = id;
        this.nom = nom;
        this.preu = preu;
        this.estoc = estoc;
    }

    public Producte(String nom, double preu, int estoc) {
        this.nom = nom;
        this.preu = preu;
        this.estoc = estoc;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public double getPreu() { return preu; }
    public int getEstoc() { return estoc; }
}
