package entity;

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

    public void calculerPrixChambre(double rdcPrix) {
        switch (this.etage) {
            case 0 -> this.setPrix(Math.min(rdcPrix, 200.0));
            case 1 -> this.setPrix(Math.min(rdcPrix + rdcPrix * 0.07, 200.0));
            case 2 -> this.setPrix(Math.min(rdcPrix + rdcPrix * 0.22, 200.0));
            case 3 -> this.setPrix(Math.min(rdcPrix + rdcPrix * 0.33, 200.0));
        }
    }
}
