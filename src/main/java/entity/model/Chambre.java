package entity.model;

public class Chambre {

    public int etage;
    public int numero;
    public double prix;

    public Chambre(int etage, int numero, double prix) {
        this.etage = etage;
        this.numero = numero;
        this.prix = prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}
