package controller;

import use_cases.CalculerPrixChambreUseCase;
import entity.Chambre;
import org.junit.jupiter.api.Test;
import presenter.ChambreMobilePresenter;
import presenter.ChambreWebPresenter;
import presenter.model.ChambreViewModel;
import gateway.StubRecupererChambre;
import use_cases.ICalculerPrixChambre;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculerPrixChambreAdapterTest {

    @Test
    void le_prix_des_chambres_rdc_est_de_100euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<Chambre> chambres = application.calculerPrixChambre(100.0);
        List<ChambreViewModel> chambresVueWeb = new ChambreWebPresenter().presente(chambres);
        List<ChambreViewModel> chambresVueMobile = new ChambreMobilePresenter().presente(chambres);

        // Then
        assertEquals("100.0 €", chambresVueWeb.get(0).getPrix());
        assertEquals("100.0 euros", chambresVueMobile.get(0).getPrix());
    }

    @Test
    void le_prix_des_chambres_1er_etage_est_de_107euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<ChambreViewModel> actualChambres = new ChambreWebPresenter().presente(application.calculerPrixChambre(100.0));

        // Then
        assertEquals("107.0 €", actualChambres.get(2).getPrix());
    }

    @Test
    void le_prix_des_chambres_2eme_etage_est_de_122euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<ChambreViewModel> actualChambres = new ChambreWebPresenter().presente(application.calculerPrixChambre(100.0));

        // Then
        assertEquals("122.0 €", actualChambres.get(5).getPrix());
    }

    @Test
    void le_prix_des_chambres_3eme_etage_est_de_133euros_si_prix_chambre_rdc_est_fixe_a_100euros() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<ChambreViewModel> actualChambres = new ChambreWebPresenter().presente(application.calculerPrixChambre(100.0));

        // Then
        assertEquals("133.0 €", actualChambres.get(7).getPrix());
    }

    @Test
    void le_prix_des_chambres_d_un_hotel_de_3_etages_est_fonction_du_prix_fixe_pour_chambre_du_rdc() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<ChambreViewModel> actualChambres = new ChambreWebPresenter().presente(application.calculerPrixChambre(50));

        // Then
        assertEquals("50.0 €", actualChambres.get(0).getPrix());
        assertEquals("53.5 €", actualChambres.get(2).getPrix());
        assertEquals("61.0 €", actualChambres.get(5).getPrix());
        assertEquals("66.5 €", actualChambres.get(7).getPrix());
    }

    @Test
    void le_prix_des_chambres_3eme_etage_est_de_200euros_si_prix_chambre_rdc_est_fixe_a_199euros() {
        //Given
        ICalculerPrixChambre application = new CalculerPrixChambreUseCase(new StubRecupererChambre());

        // When
        List<ChambreViewModel> actualChambres = new ChambreWebPresenter().presente(application.calculerPrixChambre(199.0));

        // Then
        assertEquals("200.0 €", actualChambres.get(7).getPrix());
    }
}
