package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EquipeControllerTest {

    private final IEquipeService service = mock(IEquipeService.class);
    private final EquipeController controller = new EquipeController(service);

    private EquipeDTO dto(boolean avecEntreprise) {
        EquipeDTO d = new EquipeDTO();
        d.setId(1L);
        d.setNom("Alpha");
        d.setSpecialite("Java");
        if (avecEntreprise) {
            EntrepriseDTO e = new EntrepriseDTO();
            e.setId(5L);
            d.setEntreprise(e);
        }
        return d;
    }

    @Test
    void addConvertitLeDtoAvecEntreprise() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        Equipe r = controller.addEquipe(dto(true));
        assertEquals("Alpha", r.getNom());
        assertEquals("Java", r.getSpecialite());
        assertEquals(Long.valueOf(5L), r.getEntreprise().getId());
    }

    @Test
    void updateConvertitLeDtoSansEntreprise() {
        when(service.updateEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        Equipe r = controller.updateEquipe(dto(false));
        assertNull(r.getEntreprise());
        assertEquals("Alpha", r.getNom());
    }

    @Test
    void deleteAppelleLeService() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getByIdRetourneLEquipe() {
        Equipe e = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(e);
        assertSame(e, controller.getEquipeById(1L));
    }

    @Test
    void getAllRetourneLaListe() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void getParEntreprise() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignerALEntreprise() {
        Equipe e = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignerAuProjet() {
        Equipe e = new Equipe();
        when(service.assignEquipeToProjet(1L, 7L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToProjet(1L, 7L));
    }
}
