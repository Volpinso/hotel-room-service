package presenter;

import entity.Chambre;
import presenter.model.ChambreViewModel;

import java.util.List;

public interface IChambrePresenter {

    List<ChambreViewModel> presente(List<Chambre> chambres);

    ChambreViewModel presente(Chambre chambre);
}
