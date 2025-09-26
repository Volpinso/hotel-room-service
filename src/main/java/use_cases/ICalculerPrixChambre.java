package use_cases;

import entity.model.Chambre;

import java.util.List;

public interface ICalculerPrixChambre {
    List<Chambre> calculerPrixChambre(double rdcPrix);
}
