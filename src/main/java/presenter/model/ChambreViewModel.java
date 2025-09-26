package presenter.model;

public class ChambreViewModel {

    public int etage;
    public String numero;
    public String prix;

    public ChambreViewModel(int etage, String numero, String prix) {
        this.etage = etage;
        this.numero = numero;
        this.prix = prix;
    }

    public String getPrix() {
        return prix;
    }
}
