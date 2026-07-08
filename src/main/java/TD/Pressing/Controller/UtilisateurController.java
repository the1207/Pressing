package TD.Pressing.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TD.Pressing.Dto.DtoRequests.UtilisateurDtoResquests;
import TD.Pressing.Dto.DtoResponses.UtilisateurDtoResponses;
import TD.Pressing.service.UtilisateurService;

@RestController
@RequestMapping("utilisateur")
public class UtilisateurController {
    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @PostMapping("/create")
    public UtilisateurDtoResponses create(@RequestBody UtilisateurDtoResquests utilisateurDtoResquests) {
        return utilisateurService.Create(utilisateurDtoResquests);
    }

    @GetMapping("/get/{id}")
    public UtilisateurDtoResponses get(@PathVariable Long id) {
        return utilisateurService.GetUtilisateur(id);
    }

    @PutMapping("/update/{id}")
    public UtilisateurDtoResponses update(@PathVariable Long id, @RequestBody UtilisateurDtoResquests utilisateurDtoResquests) {
        return utilisateurService.Update(id, utilisateurDtoResquests);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        utilisateurService.Delete(id);
    }
}
