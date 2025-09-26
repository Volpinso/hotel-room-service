package utils;

import entity.model.Chambre;

import java.util.List;

public class RoomUtils {

    public static final List<Chambre> DUMMY_CHAMBRES = List.of(
            new Chambre(0, 1, 50.0),
            new Chambre(0, 2, 50.0),
            new Chambre(1, 101, 55.0),
            new Chambre(1, 102, 55.0),
            new Chambre(1, 103, 55.0),
            new Chambre(2, 201, 60.0),
            new Chambre(2, 202, 60.0),
            new Chambre(3, 301, 65.0));
}
