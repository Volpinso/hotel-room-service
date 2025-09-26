package use_cases;

import entity.Chambre;

import java.util.List;

public interface ICalculerPrixChambre {
    List<Chambre> calculerPrixChambre(double rdcPrix);
}
