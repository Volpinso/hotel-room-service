package gateway;

import use_cases.IRecupererChambre;
import entity.model.Chambre;
import utils.RoomUtils;

import java.util.List;

public class StubRecupererChambre implements IRecupererChambre {


    @Override
    public List<Chambre> recupererChambres() {
        return RoomUtils.DUMMY_CHAMBRES;
    }
}
