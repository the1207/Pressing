package TD.Pressing.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import TD.Pressing.Dto.DtoRequests.UtilisateurDtoResquests;
import TD.Pressing.Dto.DtoResponses.UtilisateurDtoResponses;
import TD.Pressing.Entities.Utilisateur;

@Component
public class UtilisateurMapper {
	public Utilisateur toEntity(UtilisateurDtoResquests dto){
		Utilisateur u = new Utilisateur();
		u.setNomUtilisateur(dto.nomUtilisateur());
		u.setPassword(dto.password());
		u.setDateCreation(dto.dateCreation() == null ? LocalDate.now() : dto.dateCreation());
		u.setRole(dto.role());
		return u;
	}

	public UtilisateurDtoResponses toResponse(Utilisateur u){
		return new UtilisateurDtoResponses(
				u.getId(),
				u.getNomUtilisateur(),
				u.getPassword(),
				u.getDateCreation(),
				u.getRole()
		);
	}
}
