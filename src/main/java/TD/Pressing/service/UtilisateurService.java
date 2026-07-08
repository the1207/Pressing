package TD.Pressing.service;

import TD.Pressing.Dto.DtoRequests.UtilisateurDtoResquests;
import TD.Pressing.Dto.DtoResponses.UtilisateurDtoResponses;

public interface UtilisateurService {
	UtilisateurDtoResponses Create(UtilisateurDtoResquests utilisateurDtoResquests);
	UtilisateurDtoResponses GetUtilisateur(Long id);
	UtilisateurDtoResponses Update(Long id, UtilisateurDtoResquests utilisateurDtoResquests);
	void Delete(Long id);
}
