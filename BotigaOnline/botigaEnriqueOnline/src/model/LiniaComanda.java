package model;

// Representa una linia d una comanda
public class LiniaComanda {

    private int producteId;
    private int quantitat;
    private double preuUnitari;

    public LiniaComanda(int producteId, int quantitat, double preuUnitari) {
        this.producteId = producteId;
        this.quantitat = quantitat;
        this.preuUnitari = preuUnitari;
    }

    public int getProducteId() { return producteId; }
    public int getQuantitat() { return quantitat; }
    public double getPreuUnitari() { return preuUnitari; }
}
