package model;

import java.util.ArrayList;
import java.util.List;

public class Comanda {

    private int id;
    private int clientId;
    private double total;

    private List<LiniaComanda> linies = new ArrayList<>();

    public Comanda(int clientId) {
        this.clientId = clientId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClientId() { return clientId; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<LiniaComanda> getLinies() { return linies; }
    public void addLinia(LiniaComanda linia) { linies.add(linia); }
}
