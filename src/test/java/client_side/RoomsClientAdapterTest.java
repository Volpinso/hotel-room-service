package client_side;

import hexagon.IRoomClientPort;
import hexagon.RoomApplication;
import model.Room;
import org.junit.jupiter.api.Test;
import server_side.StubRoomServerPort;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoomsClientAdapterTest {

    @Test
    void le_prix_des_chambres_rdc_est_de_100euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(100.0);

        // Then
        assertEquals(100.0, actualRooms.get(0).getPrice());
    }

    @Test
    void le_prix_des_chambres_1er_etage_est_de_107euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(100.0);

        // Then
        assertEquals(107.0, actualRooms.get(2).getPrice());
    }

    @Test
    void le_prix_des_chambres_2eme_etage_est_de_122euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(100.0);

        // Then
        assertEquals(122.0, actualRooms.get(5).getPrice());
    }

    @Test
    void le_prix_des_chambres_3eme_etage_est_de_133euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(100.0);

        // Then
        assertEquals(133.0, actualRooms.get(7).getPrice());
    }

    @Test
    void le_prix_des_chambres_d_un_hotel_de_3_etages_est_fonction_du_prix_fixe_pour_chambre_du_rdc() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(50);

        // Then
        assertEquals(50.0, actualRooms.get(0).getPrice());
        assertEquals(53.5, actualRooms.get(2).getPrice());
        assertEquals(61.0, actualRooms.get(5).getPrice());
        assertEquals(66.5, actualRooms.get(7).getPrice());
    }

    @Test
    void le_prix_des_chambres_3eme_etage_est_de_200euros_si_prix_chambre_rdc_est_fixe_a_199euros() {
        //Given
        IRoomClientPort roomServiceLower = new RoomApplication(new StubRoomServerPort());

        // When
        List<Room> actualRooms = roomServiceLower.calculateRoomPrices(199.0);

        // Then
        assertEquals(200.0, actualRooms.get(7).getPrice());
    }
}
