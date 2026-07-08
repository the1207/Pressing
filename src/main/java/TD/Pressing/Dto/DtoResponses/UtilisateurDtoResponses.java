package TD.Pressing.Dto.DtoResponses;

import java.time.LocalDate;

import TD.Pressing.enumeration.Role;

public record UtilisateurDtoResponses (
        Long id,
        String nomUtilisateur,
        String password,
        LocalDate dateCreation,
        Role role
){}
