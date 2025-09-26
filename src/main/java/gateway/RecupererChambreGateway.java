package gateway;

import use_cases.IRecupererChambre;
import entity.model.Chambre;

import java.util.List;

public class RecupererChambreGateway implements IRecupererChambre {

    @Override
    public List<Chambre> recupererChambres() {
        // Pourrait être : Appel Base de données / Récupération dans un fichier CSV etc...
        return List.of();
    }
}
