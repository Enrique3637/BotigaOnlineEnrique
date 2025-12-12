package model;

// Representa un descompte aplicable a un producte
public class Descompte {

    private int id;
    private int producteId;
    private String tipus;
    private double valor;

    public Descompte(int id, int producteId, String tipus, double valor) {
        this.id = id;
        this.producteId = producteId;
        this.tipus = tipus;
        this.valor = valor;
    }

    public int getId() { return id; }
    public int getProducteId() { return producteId; }
    public String getTipus() { return tipus; }
    public double getValor() { return valor; }
}
