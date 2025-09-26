package entity.application;

import use_cases.ICalculerPrixChambre;
import use_cases.IRecupererChambre;
import entity.model.Chambre;

import java.util.List;

public class RoomApplication implements ICalculerPrixChambre {

    public IRecupererChambre roomServerPort;

    public RoomApplication(IRecupererChambre roomServerPort) {
        this.roomServerPort = roomServerPort;
    }

    public List<Chambre> calculerPrixChambre(double rdcPrix) {
        List<Chambre> chambres = roomServerPort.recupererChambres();
        chambres.forEach((room) -> {
            switch (room.etage) {
                case 0 -> room.setPrix(Math.min(rdcPrix, 200.0));
                case 1 -> room.setPrix(Math.min(rdcPrix + rdcPrix * 0.07, 200.0));
                case 2 -> room.setPrix(Math.min(rdcPrix + rdcPrix * 0.22, 200.0));
                case 3 -> room.setPrix(Math.min(rdcPrix + rdcPrix * 0.33, 200.0));
            }
        });
        return chambres;
    }
}
