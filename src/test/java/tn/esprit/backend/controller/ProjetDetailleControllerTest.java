package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service = mock(IProjetDetailleService.class);
    private final ProjetDetailleController controller = new ProjetDetailleController(service);

    private ProjetDetailleDTO dto() {
        ProjetDetailleDTO d = new ProjetDetailleDTO();
        d.setId(1L);
        d.setDescription("Application web");
        d.setTechnologie("Spring Boot");
        d.setCoutProvisoire(1000.0);
        d.setDateDebut(LocalDate.of(2026, 1, 15));
        return d;
    }

    @Test
    void addConvertitLeDtoEnEntite() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));
        ProjetDetaille r = controller.addProjetDetaille(dto());
        assertEquals("Application web", r.getDescription());
        assertEquals("Spring Boot", r.getTechnologie());
        assertEquals(Double.valueOf(1000.0), r.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 1, 15), r.getDateDebut());
    }

    @Test
    void updateConvertitLeDtoEnEntite() {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));
        assertEquals(Long.valueOf(1L), controller.updateProjetDetaille(dto()).getId());
    }

    @Test
    void deleteAppelleLeService() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getByIdRetourneLeProjetDetaille() {
        ProjetDetaille p = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(p);
        assertSame(p, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllRetourneLaListe() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getParProjet() {
        when(service.getProjetDetaillesByProjet(3L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assignerAuProjet() {
        ProjetDetaille p = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 3L)).thenReturn(p);
        assertSame(p, controller.assignProjetDetailleToProjet(1L, 3L));
    }
}
