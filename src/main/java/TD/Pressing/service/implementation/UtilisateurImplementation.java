package TD.Pressing.service.implementation;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import TD.Pressing.Dto.DtoRequests.UtilisateurDtoResquests;
import TD.Pressing.Dto.DtoResponses.UtilisateurDtoResponses;
import TD.Pressing.Entities.Utilisateur;
import TD.Pressing.Repositories.UtilisateurRepository;
import TD.Pressing.mapper.UtilisateurMapper;
import TD.Pressing.service.UtilisateurService;

@Service
public class UtilisateurImplementation implements UtilisateurService {

	private final UtilisateurRepository utilisateurRepository;
	private final UtilisateurMapper utilisateurMapper;

	public UtilisateurImplementation(UtilisateurRepository utilisateurRepository, UtilisateurMapper utilisateurMapper) {
		this.utilisateurRepository = utilisateurRepository;
		this.utilisateurMapper = utilisateurMapper;
	}

	@Override
	public UtilisateurDtoResponses Create(UtilisateurDtoResquests utilisateurDtoResquests) {
		Utilisateur u = utilisateurMapper.toEntity(utilisateurDtoResquests);
		if (u.getDateCreation() == null) u.setDateCreation(LocalDate.now());
		Utilisateur saved = utilisateurRepository.save(u);
		return utilisateurMapper.toResponse(saved);
	}

	@Override
	public UtilisateurDtoResponses GetUtilisateur(Long id) {
		Utilisateur u = utilisateurRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
		return utilisateurMapper.toResponse(u);
	}

	@Override
	public UtilisateurDtoResponses Update(Long id, UtilisateurDtoResquests utilisateurDtoResquests) {
		Utilisateur u = utilisateurRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
		u.setNomUtilisateur(utilisateurDtoResquests.nomUtilisateur());
		u.setPassword(utilisateurDtoResquests.password());
		u.setDateCreation(utilisateurDtoResquests.dateCreation());
		u.setRole(utilisateurDtoResquests.role());
		utilisateurRepository.save(u);
		return utilisateurMapper.toResponse(u);
	}

	@Override
	public void Delete(Long id) {
		Utilisateur u = utilisateurRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
		utilisateurRepository.deleteById(id);
	}
}
