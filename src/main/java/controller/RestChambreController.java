package controller;

import presenter.ChambreWebPresenter;
import presenter.model.ChambreViewModel;
import use_cases.ICalculerPrixChambre;

import java.util.List;

//@RestController
public class RestChambreController {

    public ChambreWebPresenter presenter;
    public ICalculerPrixChambre calculerPrixChambre;

    public RestChambreController(ChambreWebPresenter presenter, ICalculerPrixChambre calculerPrixChambre) {
        this.presenter = presenter;
        this.calculerPrixChambre = calculerPrixChambre;
    }

    //@GetMapping()
    //@ResponseStatus(HttpStatus.OK)
    public List<ChambreViewModel> recupererToutesChambres(double prixRdc) {
        return presenter.presente(calculerPrixChambre.calculerPrixChambre(prixRdc));
    }
}
