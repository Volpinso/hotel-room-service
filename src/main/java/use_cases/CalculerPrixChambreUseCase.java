package use_cases;

import entity.Chambre;

import java.util.List;

public class CalculerPrixChambreUseCase implements ICalculerPrixChambre {

    public IRecupererChambre roomServerPort;

    public CalculerPrixChambreUseCase(IRecupererChambre roomServerPort) {
        this.roomServerPort = roomServerPort;
    }

    public List<Chambre> calculerPrixChambre(double rdcPrix) {
        List<Chambre> chambres = roomServerPort.recupererChambres();
        chambres.forEach((chambre) -> {
            chambre.calculerPrixChambre(rdcPrix);
        });
        return chambres;
    }
}
