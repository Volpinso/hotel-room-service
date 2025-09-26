package presenter;

import entity.model.Chambre;
import presenter.model.ChambreViewModel;

import java.util.ArrayList;
import java.util.List;

public class ChambreMobilePresenter implements IChambrePresenter {

    @Override
    public List<ChambreViewModel> presente(List<Chambre> chambres) {
        List<ChambreViewModel> chambreViewModels = new ArrayList<>();
        chambres.forEach(c -> {
            chambreViewModels.add(this.presente(c));
        });
        return chambreViewModels;
    }

    @Override
    public ChambreViewModel presente(Chambre chambre) {
        return new ChambreViewModel(chambre.etage, "Numéro" + chambre.numero, chambre.prix + " euros");
    }
}
