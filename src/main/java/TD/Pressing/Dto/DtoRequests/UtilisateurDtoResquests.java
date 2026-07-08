package TD.Pressing.Dto.DtoRequests;

import java.time.LocalDate;

import TD.Pressing.enumeration.Role;

public record UtilisateurDtoResquests(
        String nomUtilisateur,
        String password,
        LocalDate dateCreation,
        Role role
) {}
