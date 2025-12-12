package model;

// Classe simple que representa un client de la botiga
public class Client {

    private int id;
    private String nom;
    private String correu;

    public Client(int id, String nom, String correu) {
        this.id = id;
        this.nom = nom;
        this.correu = correu;
    }

    public Client(String nom, String correu) {
        this.nom = nom;
        this.correu = correu;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getCorreu() { return correu; }

    public void setNom(String nom) { this.nom = nom; }
    public void setCorreu(String correu) { this.correu = correu; }
}
