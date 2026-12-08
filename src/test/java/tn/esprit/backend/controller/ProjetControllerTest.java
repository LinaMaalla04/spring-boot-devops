package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProjetControllerTest {

    private final IProjetService service = mock(IProjetService.class);
    private final ProjetController controller = new ProjetController(service);

    private ProjetDTO dto() {
        ProjetDTO d = new ProjetDTO();
        d.setId(1L);
        d.setSujet("Gestion de projets");
        return d;
    }

    @Test
    void addConvertitLeDtoEnEntite() {
        when(service.addProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));
        Projet r = controller.addProjet(dto());
        assertEquals(Long.valueOf(1L), r.getId());
        assertEquals("Gestion de projets", r.getSujet());
    }

    @Test
    void updateConvertitLeDtoEnEntite() {
        when(service.updateProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));
        assertEquals("Gestion de projets", controller.updateProjet(dto()).getSujet());
    }

    @Test
    void deleteAppelleLeService() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getByIdRetourneLeProjet() {
        Projet p = new Projet();
        when(service.getProjetById(1L)).thenReturn(p);
        assertSame(p, controller.getProjetById(1L));
    }

    @Test
    void getAllRetourneLaListe() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
