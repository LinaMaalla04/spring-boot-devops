package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EntrepriseControllerTest {

    private final IEntrepriseService service = mock(IEntrepriseService.class);
    private final EntrepriseController controller = new EntrepriseController(service);

    private EntrepriseDTO dto() {
        EntrepriseDTO d = new EntrepriseDTO();
        d.setId(1L);
        d.setNom("Esprit");
        d.setAdresse("Tunis");
        return d;
    }

    @Test
    void addConvertitLeDtoEnEntite() {
        when(service.addEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));
        Entreprise r = controller.addEntreprise(dto());
        assertEquals(Long.valueOf(1L), r.getId());
        assertEquals("Esprit", r.getNom());
        assertEquals("Tunis", r.getAdresse());
    }

    @Test
    void updateConvertitLeDtoEnEntite() {
        when(service.updateEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));
        Entreprise r = controller.updateEntreprise(dto());
        assertEquals("Esprit", r.getNom());
    }

    @Test
    void deleteAppelleLeService() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getByIdRetourneLEntreprise() {
        Entreprise e = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(e);
        assertSame(e, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllRetourneLaListe() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
