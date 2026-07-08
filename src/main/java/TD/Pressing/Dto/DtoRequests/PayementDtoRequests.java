package TD.Pressing.Dto.DtoRequests;

import java.time.LocalDate;

import TD.Pressing.enumeration.Statut;

public record PayementDtoRequests(
        Double montant,
        LocalDate date,
        Statut statut
) {}
